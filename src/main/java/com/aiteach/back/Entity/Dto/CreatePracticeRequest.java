package com.aiteach.back.Entity.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePracticeRequest {
    private String requirements;
    private Integer teacherId;
    private Integer studentId;
}
