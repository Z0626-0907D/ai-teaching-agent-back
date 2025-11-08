package com.aiteach.back.Service;

import com.aiteach.back.Entity.Vo.LoginInfo;
import com.aiteach.back.Entity.Dto.LoginParam;

public interface LoginService {
    LoginInfo login(LoginParam loginParam);
}
