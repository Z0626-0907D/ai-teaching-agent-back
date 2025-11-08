package com.aiteach.back.Entity.Vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UseReportVO {
    private Long useTotal;
    private String useList;
}
