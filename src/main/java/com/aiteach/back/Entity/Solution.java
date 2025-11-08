package com.aiteach.back.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Solution {
    private Integer Id;
    private String answer;
    private String examTitle;
    private LocalDateTime createTime;
    private Integer teacherId;
    private Integer status;
    private Integer teachcontentId;
    private Integer examStatus;
}
