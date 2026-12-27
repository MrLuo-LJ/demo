package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/** 系统用户实体，对应 sys_user 表。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("sys_user")
public class User {
    /** 用户主键。 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 唯一登录名。 */
    private String userName;
    /** BCrypt 密码哈希，不保存明文密码。 */
    private String passwordHash;
    /** 页面展示名称。 */
    private String displayName;
    /** 用户角色名称，例如 ADMIN 或 USER。 */
    private String role;
    /** 账号是否启用；禁用账号无法通过认证。 */
    private Boolean enabled;

    /** 插入时自动填充，对应数据库 created_at 字段。 */
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    /** 插入和更新时自动填充，对应数据库 updated_at 字段。 */
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
