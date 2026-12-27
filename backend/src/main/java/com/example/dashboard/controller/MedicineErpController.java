package com.example.dashboard.controller;

import com.example.dashboard.common.Result;
import com.example.dashboard.service.MedicineErpService;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** 药品供应链大屏接口入口，负责校验参数并返回统一响应。 */
@Validated
@RestController
@RequestMapping("/api/medicine-erp")
public class MedicineErpController {
    private final MedicineErpService medicineErpService;

    /** 注入药品供应链大屏业务服务。 */
    public MedicineErpController(MedicineErpService medicineErpService) {
        this.medicineErpService = medicineErpService;
    }

    /** 查询运营总览：GET /api/medicine-erp/overview。 */
    @GetMapping("/overview")
    public Result<Map<String, Object>> overview() {
        return Result.success(medicineErpService.getOverview());
    }

    /** 查询供应商和生产厂家地图数据：GET /api/medicine-erp/supply-map。 */
    @GetMapping("/supply-map")
    public Result<Map<String, Object>> supplyMap() {
        return Result.success(medicineErpService.getSupplyMap());
    }

    /** 查询知识图谱关系，可选按药品 ID 过滤。 */
    @GetMapping("/knowledge-graph")
    public Result<Map<String, Object>> knowledgeGraph(
            @RequestParam(required = false) @Positive Long medicineId) {
        return Result.success(medicineErpService.getKnowledgeGraph(medicineId));
    }

    /** 查询仓储三维页面侧栏库存汇总。 */
    @GetMapping("/warehouse-summary")
    public Result<Map<String, Object>> warehouseSummary() {
        return Result.success(medicineErpService.getWarehouseSummary());
    }
}
