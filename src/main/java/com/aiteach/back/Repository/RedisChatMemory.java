package com.aiteach.back.Repository;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Component
public class RedisChatMemory implements ChatMemory {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String CHAT_MEMORY_PREFIX = "chat_memory:";

    @Override
    public void add(String conversationId, List<Message> messages) {
        if (messages == null || messages.isEmpty()) {
            return;
        }

        // 获取现有消息并追加新消息
        List<Map<String, String>> existingMessages = getStoredMessages(conversationId);
        for (Message message : messages) {
            Map<String, String> msgMap = new HashMap<>();
            msgMap.put("role", message.getMessageType().name().toLowerCase());
            msgMap.put("content", message.getText());
            existingMessages.add(msgMap);
        }

        // 保存更新后的消息列表
        String key = CHAT_MEMORY_PREFIX + conversationId;
        redisTemplate.opsForValue().set(key, existingMessages);
    }

    @Override
    public List<Message> get(String conversationId, int lastN) {
        List<Map<String, String>> storedMessages = getStoredMessages(conversationId);
        List<Message> messages = convertToMessageObjects(storedMessages);

        if (lastN <= 0 || messages.isEmpty()) {
            return messages;
        }
        int fromIndex = Math.max(0, messages.size() - lastN);
        return messages.subList(fromIndex, messages.size());
    }

    @Override
    public void clear(String conversationId) {
        String key = CHAT_MEMORY_PREFIX + conversationId;
        redisTemplate.delete(key);
    }

    private List<Map<String, String>> getStoredMessages(String conversationId) {
        String key = CHAT_MEMORY_PREFIX + conversationId;
        @SuppressWarnings("unchecked")
        List<Map<String, String>> messages = (List<Map<String, String>>) redisTemplate.opsForValue().get(key);
        return messages != null ? new ArrayList<>(messages) : new ArrayList<>();
    }

    private List<Message> convertToMessageObjects(List<Map<String, String>> storedMessages) {
        List<Message> result = new ArrayList<>();
        for (Map<String, String> msgMap : storedMessages) {
            String role = msgMap.get("role");
            String content = msgMap.get("content");

            if (content == null) continue;

            Message message;
            switch (role.toLowerCase()) {
                case "user":
                    message = new UserMessage(content);
                    break;
                case "assistant":
                    message = new AssistantMessage(content);
                    break;
                case "system":
                    message = new SystemMessage(content);
                    break;
                default:
                    message = new UserMessage(content);
                    break;
            }
            result.add(message);
        }
        return result;
    }
}