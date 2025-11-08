package com.aiteach.back.Repository;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Properties;

@Slf4j
@Component
@RequiredArgsConstructor
public class LocalPdfFileRepository implements FileRepository {

    private final VectorStore vectorStore;

    // 使用绝对路径指向你的网站根目录
    private static final String BASE_DIR = "/www/wwwroot/jishe.com/data/";

    // 会话id 与 文件名的对应关系，方便查询会话历史时重新加载文件
    private final Properties chatFiles = new Properties();

    @Override
    public boolean save(String chatId, Resource resource) {
        // 确保基础目录存在
        ensureBaseDirectory();

        String filename = resource.getFilename();
        // 使用绝对路径保存文件
        File target = new File(BASE_DIR + Objects.requireNonNull(filename));

        if (!target.exists()) {
            try {
                Files.copy(resource.getInputStream(), target.toPath());
            } catch (IOException e) {
                log.error("Failed to save PDF resource.", e);
                return false;
            }
        }
        // 3.保存映射关系
        chatFiles.put(chatId, target.getAbsolutePath());
        return true;
    }

    @Override
    public Resource getFile(String chatId) {
        String filePath = chatFiles.getProperty(chatId);
        return filePath != null ? new FileSystemResource(filePath) : null;
    }

    @PostConstruct
    private void init() {
        ensureBaseDirectory();

        File propertiesFile = new File(BASE_DIR + "chat-pdf.properties");
        if (propertiesFile.exists()) {
            try (InputStream input = new FileInputStream(propertiesFile);
                 Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
                chatFiles.load(reader);
            } catch (IOException e) {
                log.error("Failed to load properties file", e);
            }
        }

        File vectorFile = new File(BASE_DIR + "chat-pdf.json");
        if (vectorFile.exists()) {
            SimpleVectorStore simpleVectorStore = (SimpleVectorStore) vectorStore;
            simpleVectorStore.load(new FileSystemResource(vectorFile));
        }
    }

    @PreDestroy
    private void persistent() {
        ensureBaseDirectory();

        try {
            // 保存properties文件
            File propertiesFile = new File(BASE_DIR + "chat-pdf.properties");
            try (Writer writer = new OutputStreamWriter(new FileOutputStream(propertiesFile), StandardCharsets.UTF_8)) {
                chatFiles.store(writer, LocalDateTime.now().toString());
            }

            // 保存向量存储
            SimpleVectorStore simpleVectorStore = (SimpleVectorStore) vectorStore;
            File vectorFile = new File(BASE_DIR + "chat-pdf.json");
            simpleVectorStore.save(vectorFile);
        } catch (IOException e) {
            log.error("Failed to persist data", e);
            throw new RuntimeException(e);
        }
    }

    private void ensureBaseDirectory() {
        File baseDir = new File(BASE_DIR);
        if (!baseDir.exists()) {
            if (baseDir.mkdirs()) {
                log.info("Created base directory: {}", BASE_DIR);
            } else {
                log.error("Failed to create base directory: {}", BASE_DIR);
            }
        }
    }
}