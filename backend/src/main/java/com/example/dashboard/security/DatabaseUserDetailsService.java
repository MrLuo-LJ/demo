package com.example.dashboard.security;

import com.example.dashboard.model.entity.User;
import com.example.dashboard.service.UserService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/** 从 sys_user 表加载用户，并将数据库角色转换为 Spring Security 权限。 */
@Service
public class DatabaseUserDetailsService implements UserDetailsService {
    /** 通过用户业务服务查询账号、密码哈希和角色。 */
    private final UserService userService;

    /** 构造用户详情服务并注入用户业务服务。 */
    public DatabaseUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    /** Spring Security 登录时按用户名加载用户及其授权信息。 */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        // 数据库只存角色名，构造 Spring Security 需要的 ROLE_ 前缀权限。
        String role = user.getRole() == null || user.getRole().trim().isEmpty()
                ? "USER"
                : user.getRole().trim();
        if (role.startsWith("ROLE_")) {
            role = role.substring("ROLE_".length());
        }

        return org.springframework.security.core.userdetails.User.withUsername(user.getUserName())
                .password(user.getPasswordHash())
                .authorities(new SimpleGrantedAuthority("ROLE_" + role))
                .disabled(!Boolean.TRUE.equals(user.getEnabled()))
                .build();
    }
}
