package com.aiteach.back.Entity.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateQaResponse {
    private List<Problem> questions;
    private String answer;
    private String examTitle;
    private LocalDateTime createTime;
    private Integer id;
    private Integer examStatus;
    private Integer closeStatus;
    private String examStudent;
}
