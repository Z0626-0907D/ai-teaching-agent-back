package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Opinion {
    private Integer id;
    private Integer identity;
    private Integer userId;
    private String userName;
    private String department;
    private String title;
    private String content;
    private Integer status;
    private LocalDateTime createTime;
}
