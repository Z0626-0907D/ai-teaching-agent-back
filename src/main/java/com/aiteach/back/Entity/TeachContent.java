package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeachContent {
    private Integer id;
    private String content;
    private String description;
    private String title;
    private LocalDateTime createTime;
    private Integer teacherId;
}
