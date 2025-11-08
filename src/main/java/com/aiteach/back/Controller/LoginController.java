package com.aiteach.back.Controller;

import com.aiteach.back.Entity.Vo.LoginInfo;
import com.aiteach.back.Entity.Dto.LoginParam;
import com.aiteach.back.Entity.Result;
import com.aiteach.back.Service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "登录相关接口")
@RestController
@RequestMapping
public class LoginController {
    @Autowired
    private LoginService loginService;

    @Operation(summary = "人员登录")
    @PostMapping("/login")
    public Result login(@RequestBody LoginParam loginParam) {
        LoginInfo loginInfo = loginService.login(loginParam);
        return Result.success(loginInfo);
    }

}
