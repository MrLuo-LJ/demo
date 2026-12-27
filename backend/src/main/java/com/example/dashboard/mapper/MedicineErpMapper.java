package com.example.dashboard.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dashboard.model.entity.Medicine;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/** 药品表通用 CRUD 和 medicine-erp 大屏聚合查询 Mapper。 */
public interface MedicineErpMapper extends BaseMapper<Medicine> {
    /** 统计有效药品品种。 */
    long countActiveMedicines();

    /** 统计当前库存预警药品。 */
    long countLowStock();

    /** 统计待审核采购单。 */
    long countPendingPurchases();

    /** 统计本月采购金额。 */
    BigDecimal sumMonthlyPurchases();

    /** 查询低库存药品列表。 */
    List<Map<String, Object>> selectLowStock();

    /** 查询近期采购单及供应商名称。 */
    List<Map<String, Object>> selectRecentPurchases();

    /** 查询近七日入库数量和批发金额趋势。 */
    List<Map<String, Object>> selectInboundTrend();

    /** 查询供应商资料；数据表没有经纬度字段。 */
    List<Map<String, Object>> selectSuppliers();

    /** 查询生产厂家资料；数据表没有经纬度字段。 */
    List<Map<String, Object>> selectProducers();

    /** 查询药品与生产厂家关系，可选按药品 ID 筛选。 */
    List<Map<String, Object>> selectMedicineProducerEdges(@Param("medicineId") Long medicineId);

    /** 查询药品与采购单关系，可选按药品 ID 筛选。 */
    List<Map<String, Object>> selectMedicinePurchaseEdges(@Param("medicineId") Long medicineId);

    /** 查询采购单与供应商关系，可选按药品 ID 筛选。 */
    List<Map<String, Object>> selectPurchaseSupplierEdges(@Param("medicineId") Long medicineId);

    /** 查询库存品种、低库存品种和临期药品汇总。 */
    Map<String, Object> selectWarehouseSummary();
}
