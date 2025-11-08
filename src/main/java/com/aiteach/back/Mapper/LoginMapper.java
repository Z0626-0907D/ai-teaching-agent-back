package com.aiteach.back.Mapper;

import com.aiteach.back.Entity.Dto.LoginParam;
import com.aiteach.back.Entity.People;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    People login(LoginParam loginParam);
}
