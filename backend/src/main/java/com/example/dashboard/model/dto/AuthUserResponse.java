package com.example.dashboard.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** 返回给前端的用户资料，不包含密码哈希。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthUserResponse {
    /** 用户主键。 */
    private Long id;
    /** 登录用户名。 */
    private String username;
    /** 前端展示名称。 */
    private String displayName;
    /** 用户角色列表。 */
    private List<String> roles;
}
