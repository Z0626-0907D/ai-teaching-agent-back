package com.aiteach.back.Service.impl;

import com.aiteach.back.Entity.Dto.AutoCheckOneRequest;
import com.aiteach.back.Entity.Vo.*;
import com.aiteach.back.Service.PythonClient;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.SerializationFeature;
import okhttp3.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class PythonClientImpl implements PythonClient {
    private static final String BASE_URL = "http://139.224.133.150:2333";

    private static final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(1000, TimeUnit.SECONDS) // 连接超时时间
            .readTimeout(1000, TimeUnit.SECONDS)   // 读取超时时间
            .writeTimeout(1000, TimeUnit.SECONDS)  // 写入超时时间
            .build();
    private static final MediaType FILE_TYPE = MediaType.get("application/octet-stream");
    private static final ObjectMapper objectMapper = new ObjectMapper();
    static {
        // 禁用 Unicode 转义，输出原始字符
        objectMapper.configure(JsonGenerator.Feature.ESCAPE_NON_ASCII, false);

        // 可选：美化输出格式
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void sendFileToPython(String dbName, MultipartFile file) throws IOException {
        // 构建 multipart/form-data 请求体
        RequestBody requestBody = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)// 用于设置请求体的类型为 multipart/form-data
                .addFormDataPart("db_name", dbName)// 添加一个名为 db_name 的表单字段，值为变量 dbName
                .addFormDataPart("files", file.getOriginalFilename(),
                        RequestBody.create(file.getBytes(), FILE_TYPE))// 上传一个文件，字段名为 files，文件名由 file.getOriginalFilename() 获取，文件内容为 file.getBytes()，MIME类型为 FILE_TYPE
                .build();

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/kb/teaching-design/files")
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {// client.newCall(request)：创建一个新的网络请求任务，.execute()：同步执行该请求
            if (!response.isSuccessful()) {
                throw new RuntimeException("创建知识库失败，docx不支持由doc直接修改后缀而来");
            }
            String responseBody = response.body().string(); // 读取一次并保存

            System.out.println("Python response: " + responseBody);
        } catch (Exception e) {
            e.printStackTrace(); // 打印完整错误信息
            throw new IOException(e.getMessage(), e);
        }
    }
    @Override
    public TeachingDesignSubmitResponse sendNamesAndFileToPython(List<String> dbNames, MultipartFile courseOutline) throws IOException {
        String sdbNames = String.join(",", dbNames);
        // 构建 multipart/form-data 请求体
        RequestBody requestBody = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)// 用于设置请求体的类型为 multipart/form-data
                .addFormDataPart("db_names", sdbNames)// 添加一个名为 db_name 的表单字段，值为变量 dbName
                .addFormDataPart("course_outline", courseOutline.getOriginalFilename(),
                        RequestBody.create(courseOutline.getBytes(), FILE_TYPE))// 上传一个文件，字段名为 files，文件名由 file.getOriginalFilename() 获取，文件内容为 file.getBytes()，MIME类型为 FILE_TYPE
                .build();

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/qa/ask")
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string(); // 读取一次并保存

            System.out.println("Python response: " + responseBody); // 正确输出内容


            return objectMapper.readValue(responseBody, new TypeReference<TeachingDesignSubmitResponse>() {});
        } catch (Exception e) {
            e.printStackTrace(); // 打印完整错误信息
            throw new IOException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public CreateQaResponse sendContentToPython(String courseContent, String requirements) throws JsonProcessingException {
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("course_content", courseContent, "requirements", requirements)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/exam/create_exam") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<CreateQaResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public OnlineStudyResponse studyChat(String message, String currentPhone, String teachContent) throws JsonProcessingException {
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("user_id", currentPhone, "message", message, "teaching_content", teachContent)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/study/chat") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<OnlineStudyResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteChat(String currentPhone) throws JsonProcessingException {
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("user_id", currentPhone)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/study/delete") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public AutoCheckOneResponse autoCheckOne(CreateQaResponse one, String answer, String course_content) throws IOException {
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("questions", one.getQuestions(), "answer", answer, "course_content", course_content, "ans", one.getAnswer())
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/exam/evaluate_exam") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<AutoCheckOneResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public AutoCheckAllResponse autoCheckAll(List<Problem> questions, String all_summary_scores) throws IOException {
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("questions", questions, "all_summary_scores", all_summary_scores)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/exam/overall_analysis") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<AutoCheckAllResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public CreatePracticeResponse createPractice(List<String> history, String requirements, String subject) throws IOException{
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("history", history, "requirements", requirements, "subject", subject)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/practice/create_practice") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<CreatePracticeResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }

    @Override
    public CorrectPracticeResponse correctPractice(List<Problem> examText, String answer) throws IOException{
        // 构造 JSON 请求体
        String jsonBody = objectMapper.writeValueAsString(
                Map.of("exam_text", examText, "answer", answer)
        );

        RequestBody requestBody = RequestBody.create(jsonBody, MediaType.get("application/json"));

        // 构建请求
        Request request = new Request.Builder()
                .url(BASE_URL + "/practice/evaluate_practice") // 替换为你实际使用的 API 路径
                .post(requestBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body().string();

            System.out.println("Python response: " + responseBody);

            return objectMapper.readValue(responseBody, new TypeReference<CorrectPracticeResponse>() {});
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("处理 Python 响应失败: " + e.getMessage(), e);
        }
    }
}
