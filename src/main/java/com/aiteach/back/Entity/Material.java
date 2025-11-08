package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Material {
    private Integer id;
    private String visitUrl;
    private Integer teacherId;
    private String teacherName;
    private String fileName;
    private LocalDateTime createTime;
    private String fileSize;
}
