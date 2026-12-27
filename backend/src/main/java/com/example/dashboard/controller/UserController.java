package com.example.dashboard.controller;

import com.example.dashboard.common.Result;
import com.example.dashboard.model.dto.AuthUserResponse;
import com.example.dashboard.model.dto.LoginRequest;
import com.example.dashboard.model.dto.LoginResponse;
import com.example.dashboard.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 登录、当前用户和 JWT 注销接口。 */
@RestController
@RequestMapping("/api/auth")
public class UserController {
    /** 认证业务服务，通过构造器注入。 */
    private final AuthService authService;

    /** 创建认证接口控制器。 */
    public UserController(AuthService authService) {
        this.authService = authService;
    }

    /** 校验用户名和密码并签发 JWT。 */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }

    /** 根据 Bearer Token 返回当前用户信息。 */
    @GetMapping("/me")
    public Result<AuthUserResponse> me(Authentication authentication) {
        return Result.success(authService.getUser(authentication.getName()));
    }

    /** JWT 为无状态令牌；注销时由前端丢弃令牌。 */
    @PostMapping("/logout")
    public Result<Void> logout() {
        return new Result<>(200, "已退出登录", null);
    }
}
