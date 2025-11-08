package com.aiteach.back.Exception;

import com.aiteach.back.Entity.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandle {
    /*@ExceptionHandler
    public Result<String> handleException(Exception e) {
        return Result.error("服务器异常，请联系管理员~");
    }*/
    @ExceptionHandler
    public Result<String> handleDuplicateKeyException(DuplicateKeyException e) {
        String msg = e.getMessage();
        int i = msg.indexOf("Duplicate entry");
        String errmsg = msg.substring(i);
        String[] s = errmsg.split(" ");
        return Result.error(s[2] + "已存在");
    }
    @ExceptionHandler
    public Result<String> handleRuntimeException(RuntimeException e) {
        return Result.error(e.getMessage());
    }
}
