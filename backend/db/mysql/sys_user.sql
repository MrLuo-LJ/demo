-- 在 dashboard 数据库中创建 Spring Security 用户表。
USE dashboard;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户主键',
    username VARCHAR(64) NOT NULL COMMENT '登录用户名',
    password_hash VARCHAR(100) NOT NULL COMMENT 'BCrypt 密码哈希，禁止存明文密码',
    display_name VARCHAR(100) NOT NULL COMMENT '展示名称',
    role VARCHAR(32) NOT NULL DEFAULT 'USER' COMMENT '用户角色，如 ADMIN、USER',
    enabled TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否启用：1 启用，0 禁用',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

-- 新用户的 password_hash 必须使用 BCryptPasswordEncoder 生成后再写入。
-- 示例（请替换为真实 BCrypt 哈希，不要把明文密码写入 SQL）：
-- INSERT INTO sys_user (username, password_hash, display_name, role, enabled)
-- VALUES ('admin', '$2a$10$请替换为生成后的BCrypt哈希', '系统管理员', 'ADMIN', 1);
