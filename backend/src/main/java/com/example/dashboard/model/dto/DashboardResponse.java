package com.example.dashboard.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** 大屏接口响应主体，包含指标列表和数据生成时间。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {
    /** 页面展示的指标集合。 */
    private List<MetricItem> metrics;
    /** 响应数据生成时间，Unix 毫秒时间戳。 */
    private long updatedAt;
}
