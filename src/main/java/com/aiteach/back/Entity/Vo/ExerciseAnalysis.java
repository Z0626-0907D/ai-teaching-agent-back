package com.aiteach.back.Entity.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseAnalysis {
    private Integer id;
    private String type;
    private Integer score;
    private String result;
    private String explanation;
    private String answer;
}
