package com.example.dashboard.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.dashboard.model.entity.User;

/** 用户业务接口，扩展 MyBatis-Plus 提供的通用服务能力。 */
public interface UserService extends IService<User> {
    /** 按登录用户名查找用户。 */
    User getByUsername(String username);
}
