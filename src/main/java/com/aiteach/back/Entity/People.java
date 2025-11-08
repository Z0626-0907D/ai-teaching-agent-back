package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class People {
    private Integer id;
    private String username;
    private String name;
    private String department;
    private Integer status;
    private String password;
    private String phone;
    private Integer identity;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
