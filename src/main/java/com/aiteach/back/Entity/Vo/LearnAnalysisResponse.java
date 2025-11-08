package com.aiteach.back.Entity.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LearnAnalysisResponse {
    private List<Double> accuracy;
    private Double average_score;
    private String summary;
    private Integer unpass;
    private Integer unsubmit;
    private Integer total;
}
