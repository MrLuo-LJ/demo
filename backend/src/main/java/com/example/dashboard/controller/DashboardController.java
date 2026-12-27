package com.example.dashboard.controller;

import com.example.dashboard.common.Result;
import com.example.dashboard.model.dto.DashboardResponse;
import com.example.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 大屏相关 HTTP 接口入口，负责接收请求并委托给 Service。 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DashboardController {
    /** 大屏业务服务，由 Spring 通过构造器注入。 */

    private final DashboardService dashboardService;

//    public DashboardController(DashboardService dashboardService) {
//        this.dashboardService = dashboardService;
//    }

    /** 服务健康检查接口：GET /api/health。 */
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("UP");
    }

    /** 查询大屏指标接口：GET /api/dashboard。 */
    @GetMapping("/dashboard")
    public Result<DashboardResponse> dashboard() {
        return Result.success(dashboardService.getDashboard());
    }
}
