package com.example.dashboard.service.impl;

import com.example.dashboard.mapper.MedicineErpMapper;
import com.example.dashboard.service.MedicineErpService;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

/** 从 medicine-erp 业务表读取并组装前端大屏数据。 */
@Service
public class MedicineErpServiceImpl implements MedicineErpService {
    private final MedicineErpMapper medicineErpMapper;

    /** 注入业务查询 Mapper。 */
    public MedicineErpServiceImpl(MedicineErpMapper medicineErpMapper) {
        this.medicineErpMapper = medicineErpMapper;
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Object> getOverview() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("medicineCount", medicineErpMapper.countActiveMedicines());
        data.put("lowStockCount", medicineErpMapper.countLowStock());
        data.put("pendingPurchaseCount", medicineErpMapper.countPendingPurchases());
        data.put("monthlyPurchaseAmount", medicineErpMapper.sumMonthlyPurchases());
        data.put("lowStockItems", medicineErpMapper.selectLowStock());
        data.put("recentPurchases", medicineErpMapper.selectRecentPurchases());
        data.put("inboundTrend", medicineErpMapper.selectInboundTrend());
        return data;
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Object> getSupplyMap() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("suppliers", medicineErpMapper.selectSuppliers());
        data.put("producers", medicineErpMapper.selectProducers());
        // 当前 SQL 只保存地址文本，避免给前端伪造经纬度。
        data.put("hasCoordinates", false);
        return data;
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Object> getKnowledgeGraph(Long medicineId) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("medicineProducerEdges", medicineErpMapper.selectMedicineProducerEdges(medicineId));
        data.put("medicinePurchaseEdges", medicineErpMapper.selectMedicinePurchaseEdges(medicineId));
        data.put("purchaseSupplierEdges", medicineErpMapper.selectPurchaseSupplierEdges(medicineId));
        return data;
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Object> getWarehouseSummary() {
        return medicineErpMapper.selectWarehouseSummary();
    }
}
