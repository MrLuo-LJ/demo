package com.example.dashboard.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.web.context.WebServerApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/** 应用完成启动后输出后端接口访问地址。 */
@Component
public class StartupInfoLogger implements ApplicationListener<ApplicationReadyEvent> {
    /** 记录启动提示到 Spring Boot 控制台日志。 */
    private static final Logger log = LoggerFactory.getLogger(StartupInfoLogger.class);

    /** 仅在 Spring 容器和内嵌 Web 服务全部就绪后输出接口地址。 */
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        if (!(event.getApplicationContext() instanceof WebServerApplicationContext)) {
            return;
        }
        WebServerApplicationContext context = (WebServerApplicationContext) event.getApplicationContext();
        Environment environment = context.getEnvironment();
        int port = context.getWebServer().getPort();
        String contextPath = environment.getProperty("server.servlet.context-path", "");
        String baseUrl = "http://localhost:" + port + contextPath;

        log.info("\n----------------------------------------------------------\n"
                + "后端服务启动成功，接口已就绪！\n"
                + "服务地址：{}\n"
                + "健康检查：{}\n"
                + "大屏数据：{}\n"
                + "----------------------------------------------------------",
                baseUrl, baseUrl + "/api/health", baseUrl + "/api/dashboard");
    }
}
