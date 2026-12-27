package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/** stock_provider 供应商表实体。 */
@Data @NoArgsConstructor @TableName("stock_provider")
public class MedicineSupplier {
    /** 供应商主键。 */ @TableId(value="provider_id", type=IdType.AUTO) private Long providerId;
    /** 供应商名称。 */ private String providerName;
    /** 联系人。 */ private String contactName;
    /** 联系人手机。 */ private String contactMobile;
    /** 联系电话。 */ private String contactTel;
    /** 银行账号。 */ private String bankAccount;
    /** 供应商地址。 */ private String providerAddress;
    /** 启用状态。 */ private String status;
    /** 删除标志。 */ private String delFlag;
    /** 创建时间。 */ private LocalDateTime createTime;
    /** 修改时间。 */ private LocalDateTime updateTime;
}
