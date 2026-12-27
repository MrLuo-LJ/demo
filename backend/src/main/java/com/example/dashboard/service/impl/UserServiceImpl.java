package com.example.dashboard.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.dashboard.mapper.UserMapper;
import com.example.dashboard.model.entity.User;
import com.example.dashboard.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/** 用户业务实现，复用 MyBatis-Plus 通用 CRUD，并提供用户名查询。 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    /** 数据缺省时使用的默认角色名。 */
    @Value("${security.user.default-role:USER}")
    private String defaultRole;

    @Override
    public User getByUsername(String username) {
        User user = lambdaQuery().eq(User::getUserName, username).one();
        if (user != null && (user.getRole() == null || user.getRole().trim().isEmpty())) {
            user.setRole(defaultRole);
        }
        return user;
    }
}
