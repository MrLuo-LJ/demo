package com.example.dashboard.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.dashboard.mapper.UserMapper;
import com.example.dashboard.model.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/** 用于本地生成 sys_user.password_hash 的 BCrypt 哈希。 */
@SpringBootTest
class PasswordHashGeneratorTest {
    /** 本地示例密码；生成自己的哈希时请替换为实际登录密码。 */
    private static final String RAW_PASSWORD = "123456";

    @Autowired
    private UserMapper userMapper;

    /** 对上方配置的明文密码生成 BCrypt 哈希并输出。 */
    @Test
    void generateBcryptPasswordHash() {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String passwordHash = passwordEncoder.encode(RAW_PASSWORD);

        System.out.println("BCrypt 哈希（复制到 sys_user.password_hash）：" + passwordHash);
        System.out.println("本次明文密码：" + RAW_PASSWORD);
        System.out.println("校验结果：" + passwordEncoder.matches(RAW_PASSWORD, passwordHash));
    }
    @Test
    void generatePasswordHash() {
        String username = "admin";
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserName, username); // 注意：若实体类字段为 userName，请改回 User::getUserName
        User user = userMapper.selectOne(queryWrapper);

        System.out.println("查询结果：" + user);
    }
}
