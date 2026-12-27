package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** stock_inventory_log 入库流水表实体。 */
@Data @NoArgsConstructor @TableName("stock_inventory_log")
public class MedicineInventoryLog {
    /** 入库流水主键。 */ @TableId("inventory_log_id") private String inventoryLogId;
    /** 来源采购单号。 */ private String purchaseId;
    /** 药品 ID。 */ private Long medicinesId;
    /** 入库数量。 */ private Integer inventoryLogNum;
    /** 批发单价。 */ private BigDecimal tradePrice;
    /** 处方价。 */ private BigDecimal prescriptionPrice;
    /** 批发金额。 */ private BigDecimal tradeTotalAmount;
    /** 处方金额。 */ private BigDecimal prescriptionTotalAmount;
    /** 生产批次号。 */ private String batchNumber;
    /** 药品名称快照。 */ private String medicinesName;
    /** 药品分类快照。 */ private String medicinesType;
    /** 处方类型快照。 */ private String prescriptionType;
    /** 厂家 ID。 */ private Long producerId;
    /** 包装换算量。 */ private Integer conversion;
    /** 计量单位。 */ private String unit;
    /** 供应商 ID。 */ private Long providerId;
    /** 入库时间。 */ private LocalDateTime createTime;
    /** 操作人。 */ private String createBy;
}
