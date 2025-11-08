package com.aiteach.back.Entity.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AutoCheckOneResponse {
    private List<ExerciseAnalysis> score_result;
    private String summary;
    private String answer;
    private Integer id;
}
