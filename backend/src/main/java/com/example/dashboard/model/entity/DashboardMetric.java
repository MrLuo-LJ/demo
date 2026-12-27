package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 大屏指标实体，与数据库 dashboard_metric 表映射。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("dashboard_metric")
public class DashboardMetric {
    /** 主键，新增记录时由数据库自增生成。 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 指标名称，例如今日访问量。 */
    private String label;
    /** 指标展示值。 */
    private String value;
    /** 指标补充说明，例如较昨日的变化。 */
    private String note;
    /** 展示排序值，对应数据库 sort_order 字段。 */
    private Integer sortOrder;
}
