package com.aiteach.back.Interceptor;

import com.aiteach.back.Utils.CurrentHolder;
import com.aiteach.back.Utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentHolder.remove();
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1. 获取请求体中的token
        String token = request.getHeader("Token");
        if (token == null || token.isEmpty()) {
            response.setStatus(401);
            return false;
        }

        //2. 验证token
        try {
            Claims claims = JwtUtil.parseJwt(token);
            String phone = claims.get("phone").toString();
            CurrentHolder.setCurrentPhone(phone);
        } catch (Exception e) {
            response.setStatus(401);
            return false;
        }
        return true;
    }
}
