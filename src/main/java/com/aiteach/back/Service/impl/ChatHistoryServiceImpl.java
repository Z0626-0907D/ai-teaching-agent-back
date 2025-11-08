package com.aiteach.back.Service.impl;

import com.aiteach.back.Service.ChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Override
    public void save(String userId, String chatId) {
        // 如果redis中没有userId这个键对应的值，则创建一个空列表
        String key = userId;
        List<String> chatList =  (List<String>) redisTemplate.opsForValue().get(key);

        if (chatList == null) {
            chatList = new ArrayList<>();
        }
        // 如果chatId不在列表中，则将chatId添加到列表中
        if (!chatList.contains(chatId)) {
            chatList.add(chatId);
            redisTemplate.opsForValue().set(key, chatList);
        }
    }

    @Override
    public List<String> getAllChatId(String userId) {
        List<String> chatList =  (List<String>) redisTemplate.opsForValue().get(userId);
        return chatList != null ? chatList : new ArrayList<>();
    }
}
