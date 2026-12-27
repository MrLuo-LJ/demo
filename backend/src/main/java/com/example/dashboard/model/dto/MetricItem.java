package com.example.dashboard.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 单个大屏指标的数据传输对象。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricItem {
    /** 指标名称。 */
    private String label;
    /** 指标值。 */
    private String value;
    /** 指标说明文字。 */
    private String note;
}
