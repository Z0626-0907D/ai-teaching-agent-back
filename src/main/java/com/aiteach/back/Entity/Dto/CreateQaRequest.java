package com.aiteach.back.Entity.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateQaRequest {
    private String questionTitle;
    private String requirements;
    private Integer teachcontentId;
    private Integer teacherId;
}
