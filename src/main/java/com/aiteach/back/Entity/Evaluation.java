package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evaluation {
    private Integer id;
    private String type;
    private Integer score;
    private String result;
    private String explanation;
    private Integer overviewId;
    private LocalDateTime createTime;
}
