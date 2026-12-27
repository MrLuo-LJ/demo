package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** stock_purchase 采购单表实体。 */
@Data @NoArgsConstructor @TableName("stock_purchase")
public class MedicinePurchase {
    /** 采购单号。 */ @TableId("purchase_id") private String purchaseId;
    /** 供应商 ID，原表保存为字符类型。 */ private String providerId;
    /** 采购批发总额。 */ private BigDecimal purchaseTradeTotalAmount;
    /** 单据状态字典值。 */ private String status;
    /** 申请人 ID。 */ private Long applyUserId;
    /** 申请人姓名。 */ private String applyUserName;
    /** 入库操作人。 */ private String storageOptUser;
    /** 入库操作时间。 */ private LocalDateTime storageOptTime;
    /** 创建时间。 */ private LocalDateTime createTime;
    /** 修改时间。 */ private LocalDateTime updateTime;
    /** 审核信息。 */ private String examine;
}
