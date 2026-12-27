package com.example.dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

/** Spring Boot 应用启动入口，同时扫描 MyBatis-Plus Mapper 接口。 */
@SpringBootApplication
@MapperScan("com.example.dashboard.mapper")
public class ProjectApplication {
    /** 启动内嵌 Web 容器并加载 Spring 应用上下文。 */
    public static void main(String[] args) {
        SpringApplication.run(ProjectApplication.class, args);
    }
}
