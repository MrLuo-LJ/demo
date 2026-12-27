package com.example.dashboard.service.impl;

import com.example.dashboard.model.dto.AuthUserResponse;
import com.example.dashboard.model.dto.LoginRequest;
import com.example.dashboard.model.dto.LoginResponse;
import com.example.dashboard.model.entity.User;
import com.example.dashboard.service.UserService;
import com.example.dashboard.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/** AuthService 的实现，负责账号密码认证和访问 JWT 签发。 */
@Service
public class AuthServiceImpl implements AuthService {
    /** Spring Security 认证入口，负责调用 UserDetailsService 和密码编码器。 */
    private final AuthenticationManager authenticationManager;
    /** 负责对 JWT claims 进行签名。 */
    private final JwtEncoder jwtEncoder;
    /** 用户业务服务，用于读取已认证用户的展示资料。 */
    private final UserService userService;
    /** 访问令牌有效期，单位为秒。 */
    private final long expirationSeconds;

    /** 注入认证、令牌签名及用户数据依赖。 */
    public AuthServiceImpl(
            AuthenticationManager authenticationManager,
            JwtEncoder jwtEncoder,
            UserService userService,
            @Value("${security.jwt.expiration-seconds:1800}") long expirationSeconds) {
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
        this.userService = userService;
        this.expirationSeconds = expirationSeconds;
    }

    /** 认证账号密码，生成包含用户标识、角色和过期时间的 JWT。 */
    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 认证通过后读取用户资料，作为 JWT 声明和登录响应的数据来源。
        User user = userService.getByUsername(authentication.getName());
        Instant issuedAt = Instant.now();
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.startsWith("ROLE_") ? role.substring(5) : role)
                .collect(Collectors.toList());

        // 使用固定 issuer 和配置的有效期创建令牌声明。
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("dashboard-api")
                .issuedAt(issuedAt)
                .expiresAt(issuedAt.plusSeconds(expirationSeconds))
                .subject(user.getUserName())
                .claim("userId", user.getId())
                .claim("displayName", user.getDisplayName())
                .claim("roles", roles)
                .build();

        // 按 HS256 算法对声明签名，前端随后以 Bearer Token 方式发送。
        String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims
        )).getTokenValue();

        AuthUserResponse userResponse = new AuthUserResponse(
                user.getId(), user.getUserName(), user.getDisplayName(), roles
        );
        return new LoginResponse(token, "Bearer", expirationSeconds, userResponse);
    }

    /** 根据 JWT subject 查询当前用户；用户已删除时按未认证处理。 */
    @Override
    public AuthUserResponse getUser(String username) {
        User user = userService.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Authenticated user no longer exists");
        }
        List<String> roles = user.getRole() == null
                ? Collections.<String>emptyList()
                : Collections.singletonList(user.getRole().replaceFirst("^ROLE_", ""));
        return new AuthUserResponse(user.getId(), user.getUserName(), user.getDisplayName(), roles);
    }
}
