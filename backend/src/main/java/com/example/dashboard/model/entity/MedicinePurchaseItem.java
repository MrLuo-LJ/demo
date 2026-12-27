package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/** stock_purchase_item 采购明细表实体。 */
@Data @NoArgsConstructor @TableName("stock_purchase_item")
public class MedicinePurchaseItem {
    /** 明细主键。 */ @TableId("item_id") private String itemId;
    /** 采购单号。 */ private String purchaseId;
    /** 药品 ID。 */ private Long medicinesId;
    /** 采购数量。 */ private Integer purchaseNumber;
    /** 批发单价。 */ private BigDecimal tradePrice;
    /** 批发金额。 */ private BigDecimal tradeTotalAmount;
    /** 生产批次号。 */ private String batchNumber;
    /** 明细备注。 */ private String remark;
    /** 冗余药品名称。 */ private String medicinesName;
    /** 药品分类。 */ private String medicinesType;
    /** 处方类型。 */ private String prescriptionType;
    /** 厂家 ID。 */ private Long producerId;
    /** 包装换算量。 */ private Integer conversion;
    /** 计量单位。 */ private String unit;
    /** 检索关键词。 */ private String keywords;
}
