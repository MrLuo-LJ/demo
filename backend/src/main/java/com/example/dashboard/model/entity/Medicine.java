package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** stock_medicines 药品档案表实体。 */
@Data
@NoArgsConstructor
@TableName("stock_medicines")
public class Medicine {
    /** 药品主键。 */ @TableId(value="medicines_id", type=IdType.AUTO) private Long medicinesId;
    /** 药品编号。 */ private String medicinesNumber;
    /** 药品名称。 */ private String medicinesName;
    /** 药品分类字典值。 */ private String medicinesType;
    /** 处方类型字典值。 */ private String prescriptionType;
    /** 处方价格。 */ private BigDecimal prescriptionPrice;
    /** 计量单位。 */ private String unit;
    /** 包装换算量。 */ private Integer conversion;
    /** 检索关键词。 */ private String keywords;
    /** 厂家 ID，原表为字符类型。 */ private String producerId;
    /** 药品启用状态。 */ private String status;
    /** 当前库存量。 */ private BigDecimal medicinesStockNum;
    /** 库存预警阈值。 */ private BigDecimal medicinesStockDangerNum;
    /** 创建时间。 */ private LocalDateTime createTime;
    /** 修改时间。 */ private LocalDateTime updateTime;
    /** 创建人。 */ private String createBy;
    /** 修改人。 */ private String updateBy;
    /** 删除标志。 */ private String delFlag;
    /** 保质期数值，原表未注明单位。 */ private Long shelfLife;
    /** 生产日期。 */ private LocalDate productionDate;
    /** 数据问题描述。 */ private String questionDesc;
}
