package com.aiteach.back.Entity.Vo;

import com.aiteach.back.Entity.KbName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KbNameResponse {
    private List<KbName> dbList;
}
