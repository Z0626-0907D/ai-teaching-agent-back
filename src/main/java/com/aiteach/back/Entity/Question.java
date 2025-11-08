package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Question {
    private Integer Id;
    private String content;
    private String type;
    private Integer solutionId;
    private LocalDateTime createTime;
    private Integer maxScore;
}
