package com.aiteach.back.Entity.Vo;

import lombok.Data;
import org.springframework.ai.chat.messages.Message;

@Data
public class MessageVO {
    private String role;
    private String content;
    public MessageVO(Message message) {
        switch (message.getMessageType()) {
            case USER:
                this.role = "user";
                break;
            case ASSISTANT:
                this.role = "assistant";
                break;
            default:
                throw new IllegalArgumentException("Invalid message type: " + message.getMessageType());
        }
        this.content = message.getText();
    }
}
