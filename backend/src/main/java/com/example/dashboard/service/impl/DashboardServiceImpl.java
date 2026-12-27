package com.example.dashboard.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.dashboard.model.dto.DashboardResponse;
import com.example.dashboard.model.dto.MetricItem;
import com.example.dashboard.model.entity.DashboardMetric;
import com.example.dashboard.mapper.DashboardMetricMapper;
import com.example.dashboard.service.DashboardService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/** 大屏业务逻辑实现，通过 MyBatis-Plus Mapper 读取指标。 */
@Service
public class DashboardServiceImpl implements DashboardService {
    /** 指标表的数据访问对象。 */
    private final DashboardMetricMapper metricMapper;

    public DashboardServiceImpl(DashboardMetricMapper metricMapper) {
        this.metricMapper = metricMapper;
    }

    @Override
    public DashboardResponse getDashboard() {
        // 按 sort_order 排序后，将持久化实体转换为接口 DTO。
        List<MetricItem> metrics = metricMapper.selectList(
                Wrappers.<DashboardMetric>lambdaQuery().orderByAsc(DashboardMetric::getSortOrder)
        ).stream().map(item -> new MetricItem(item.getLabel(), item.getValue(), item.getNote())).collect(Collectors.toList());
        // 返回查询结果，并记录本次组装响应的时间戳（毫秒）。
        return new DashboardResponse(metrics, System.currentTimeMillis());
    }
}
