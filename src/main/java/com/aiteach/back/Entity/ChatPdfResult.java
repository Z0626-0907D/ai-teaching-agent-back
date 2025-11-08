package com.aiteach.back.Entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChatPdfResult {
    private Integer ok;
    private String msg;

    private ChatPdfResult(Integer ok, String msg) {
        this.ok = ok;
        this.msg = msg;
    }

    public static ChatPdfResult ok() {
        return new ChatPdfResult(1, "ok");
    }

    public static ChatPdfResult fail(String msg) {
        return new ChatPdfResult(0, msg);
    }
}
