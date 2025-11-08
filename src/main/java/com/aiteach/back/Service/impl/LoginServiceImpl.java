package com.aiteach.back.Service.impl;

import com.aiteach.back.Entity.Vo.LoginInfo;
import com.aiteach.back.Entity.Dto.LoginParam;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Mapper.LoginMapper;
import com.aiteach.back.Service.LoginService;
import com.aiteach.back.Utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;

    @Override
    public LoginInfo login(LoginParam loginParam) {
        loginParam.setPassword(DigestUtils.md5DigestAsHex(loginParam.getPassword().getBytes()));
        People people = loginMapper.login(loginParam);
        if (people == null) {
            throw new RuntimeException("手机号或密码错误");
        }
        if (people.getStatus() == 0) {
            throw new RuntimeException("用户状态异常，请联系管理员~");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", people.getId());
        claims.put("phone", people.getPhone());
        claims.put("username", people.getUsername());
        return new LoginInfo(people.getId(), people.getUsername(), people.getDepartment(), people.getPhone(), JwtUtil.createJwt(claims));
    }
}
