package com.aiteach.back.Entity.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AutoCheckOneRequest {
    private Integer id;
    private Integer studentId;
    private String answer;
}
