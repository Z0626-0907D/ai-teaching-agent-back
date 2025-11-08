package com.aiteach.back.Entity.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "自动")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AutoCheckAllRequest {
    private Integer id;
}
