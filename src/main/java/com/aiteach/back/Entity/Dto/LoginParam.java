package com.aiteach.back.Entity.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "人员登录时传递的数据模型")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginParam {
    @Schema(description = "身份")
    private Integer identity;
    @Schema(description = "手机号")
    private String phone;
    @Schema(description = "密码")
    private String password;
}
