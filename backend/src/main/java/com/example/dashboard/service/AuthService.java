package com.example.dashboard.service;

import com.example.dashboard.model.dto.AuthUserResponse;
import com.example.dashboard.model.dto.LoginRequest;
import com.example.dashboard.model.dto.LoginResponse;

/** 登录与当前用户查询的业务接口。 */
public interface AuthService {
    /** 校验登录凭据并签发访问令牌。 */
    LoginResponse login(LoginRequest request);

    /** 按用户名读取当前用户资料。 */
    AuthUserResponse getUser(String username);
}
