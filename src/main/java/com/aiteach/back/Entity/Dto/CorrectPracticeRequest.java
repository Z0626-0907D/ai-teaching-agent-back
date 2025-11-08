package com.aiteach.back.Entity.Dto;

import com.aiteach.back.Entity.Vo.Problem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CorrectPracticeRequest {
    private List<Problem> exam_text;
    private String answer;
    private Integer studentId;
    private Integer teacherId;
}
