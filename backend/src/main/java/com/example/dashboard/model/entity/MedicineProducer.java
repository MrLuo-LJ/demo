package com.example.dashboard.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/** stock_producer 生产厂家表实体。 */
@Data @NoArgsConstructor @TableName("stock_producer")
public class MedicineProducer {
    /** 厂家主键。 */ @TableId(value="producer_id", type=IdType.AUTO) private Long producerId;
    /** 厂家名称。 */ private String producerName;
    /** 厂家简码。 */ private String producerCode;
    /** 厂家地址。 */ private String producerAddress;
    /** 厂家电话。 */ private String producerTel;
    /** 厂家联系人。 */ private String producerPerson;
    /** 搜索关键词。 */ private String keywords;
    /** 启用状态。 */ private String status;
    /** 创建时间。 */ private LocalDateTime createTime;
    /** 修改时间。 */ private LocalDateTime updateTime;
}
