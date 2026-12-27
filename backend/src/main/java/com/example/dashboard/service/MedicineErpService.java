package com.example.dashboard.service;

import java.util.Map;

/** 提供药品供应链四个主界面的查询业务。 */
public interface MedicineErpService {
    /** 查询运营总览所需的指标、预警、采购和入库趋势。 */
    Map<String, Object> getOverview();
    /** 查询地图上的供应商和生产厂家。 */
    Map<String, Object> getSupplyMap();
    /** 查询药品与厂家、采购单及供应商的关系。 */
    Map<String, Object> getKnowledgeGraph(Long medicineId);
    /** 查询三维仓储侧栏使用的库存汇总。 */
    Map<String, Object> getWarehouseSummary();
}
