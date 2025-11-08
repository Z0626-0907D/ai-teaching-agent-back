package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KbName {
    private Integer id;
    private String dbName;
    private LocalDateTime createTime;
    private Integer teacherId;
}
