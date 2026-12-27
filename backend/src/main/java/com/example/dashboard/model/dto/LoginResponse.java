package com.example.dashboard.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 登录成功响应，包含访问令牌和当前用户资料。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    /** 签名后的访问令牌。 */
    private String token;
    /** 令牌类型，当前固定为 Bearer。 */
    private String tokenType;
    /** 令牌剩余有效时长，单位为秒。 */
    private long expiresIn;
    /** 当前登录用户资料。 */
    private AuthUserResponse user;
}
