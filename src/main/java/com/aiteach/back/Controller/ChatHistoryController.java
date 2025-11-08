package com.aiteach.back.Controller;

import com.aiteach.back.Entity.Vo.MessageVO;
import com.aiteach.back.Repository.RedisChatMemory;
import com.aiteach.back.Service.ChatHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/ai/history")
public class ChatHistoryController {
    private final ChatMemory chatMemory;
    private final ChatHistoryService chatHistoryService;
    @GetMapping("/{userId}")
    public List<String> getAllChatId(@PathVariable String userId) {
        return chatHistoryService.getAllChatId(userId);
    }

    @GetMapping("/{userId}/{chatId}")
    public List<MessageVO> getChatHistory(@PathVariable String userId, @PathVariable String chatId) {
        List<Message> messages = chatMemory.get(chatId, Integer.MAX_VALUE);
        if (messages == null) {
            return List.of();
        }
//        return messages.stream().map(message -> new MessageVO(message)).toList();
        return messages.stream().map(MessageVO::new).toList();
    }
}
