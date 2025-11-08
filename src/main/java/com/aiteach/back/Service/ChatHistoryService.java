package com.aiteach.back.Service;

import java.util.List;

public interface ChatHistoryService {
    void save(String userId, String chatId);
    List<String> getAllChatId(String userId);
}
