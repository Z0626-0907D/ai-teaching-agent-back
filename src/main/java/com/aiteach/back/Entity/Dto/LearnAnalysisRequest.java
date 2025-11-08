package com.aiteach.back.Entity.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LearnAnalysisRequest {
    private Integer solutionId;
    private Integer teacherId;
}
