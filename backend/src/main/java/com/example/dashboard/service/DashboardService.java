package com.example.dashboard.service;

import com.example.dashboard.model.dto.DashboardResponse;

/** 大屏业务服务接口，隔离 Controller 与具体数据访问实现。 */
public interface DashboardService {
    /** 查询大屏所需的指标数据及更新时间。 */
    DashboardResponse getDashboard();
}
