package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Condense {
    private Integer id;
    private String summary;
    private Integer solutionId;
    private LocalDateTime createTime;
}
