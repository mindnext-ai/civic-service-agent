package com.zzys.controller.villageManagement;

import com.zzys.entity.Field;
import com.zzys.service.FieldService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 农田信息管理控制器
 */
@RestController
@RequestMapping("/fields")
@CrossOrigin(origins = "*")
public class FieldController {

    @Autowired
    private FieldService fieldService;

    /**
     * 分页查询农田列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getFields(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String fieldName,
            @RequestParam(required = false) String landType,
            @RequestParam(required = false) String mainCrop,
            @RequestParam(required = false) String subsidyStatus) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("fieldName", fieldName);
            params.put("landType", landType);
            params.put("mainCrop", mainCrop);
            params.put("subsidyStatus", subsidyStatus);

            System.out.println("Controller接收到的参数:");
            System.out.println("fieldName: " + fieldName + " (null? " + (fieldName == null) + ")");
            System.out.println("landType: " + landType + " (null? " + (landType == null) + ")");
            System.out.println("mainCrop: " + mainCrop + " (null? " + (mainCrop == null) + ")");
            System.out.println("subsidyStatus: " + subsidyStatus + " (null? " + (subsidyStatus == null) + ")");

            Map<String, Object> result = fieldService.getFieldPage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取农田详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Field> getFieldById(@PathVariable Long id) {
        try {
            Field field = fieldService.getFieldById(id);
            if (field == null) {
                return ApiResponse.notFound("农田信息不存在");
            }
            return ApiResponse.success("查询成功", field);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 搜索农田
     */
    @GetMapping("/search")
    public ApiResponse<List<Field>> searchFields(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String landType) {
        try {
            List<Field> fields = fieldService.searchFields(keyword, landType);
            return ApiResponse.success("搜索成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 根据农民ID查询农田
     */
    @GetMapping("/farmer/{farmerId}")
    public ApiResponse<List<Field>> getFieldsByFarmerId(@PathVariable Long farmerId) {
        try {
            List<Field> fields = fieldService.getFieldsByFarmerId(farmerId);
            return ApiResponse.success("查询成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据村庄ID查询农田
     */
    @GetMapping("/village/{villageId}")
    public ApiResponse<List<Field>> getFieldsByVillageId(@PathVariable Long villageId) {
        try {
            List<Field> fields = fieldService.getFieldsByVillageId(villageId);
            return ApiResponse.success("查询成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据地理编码查询农田
     */
    @GetMapping("/location/{locationCode}")
    public ApiResponse<Field> getFieldByLocationCode(@PathVariable String locationCode) {
        try {
            Field field = fieldService.getFieldByLocationCode(locationCode);
            if (field == null) {
                return ApiResponse.notFound("农田信息不存在");
            }
            return ApiResponse.success("查询成功", field);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据作物类型查询农田
     */
    @GetMapping("/crop/{crop}")
    public ApiResponse<List<Field>> getFieldsByCrop(@PathVariable String crop) {
        try {
            List<Field> fields = fieldService.getFieldsByCrop(crop);
            return ApiResponse.success("查询成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 创建农田
     */
    @PostMapping
    public ApiResponse<Boolean> createField(@RequestBody Field field) {
        try {
            // 参数验证
            if (field.getFieldName() == null || field.getFieldName().trim().isEmpty()) {
                return ApiResponse.badRequest("农田名称不能为空");
            }
            if (field.getFarmerId() == null) {
                return ApiResponse.badRequest("责任农民ID不能为空");
            }
            if (field.getLocationCode() == null || field.getLocationCode().trim().isEmpty()) {
                return ApiResponse.badRequest("地理编码不能为空");
            }
            if (field.getLandType() == null || field.getLandType().trim().isEmpty()) {
                return ApiResponse.badRequest("土地类型不能为空");
            }
            if (field.getSoilType() == null || field.getSoilType().trim().isEmpty()) {
                return ApiResponse.badRequest("土壤类型不能为空");
            }
            if (field.getFieldArea() == null || field.getFieldArea().doubleValue() <= 0) {
                return ApiResponse.badRequest("农田面积必须大于0");
            }
            if (field.getRightType() == null || field.getRightType().trim().isEmpty()) {
                return ApiResponse.badRequest("权利类型不能为空");
            }
            if (field.getMainCrop() == null || field.getMainCrop().trim().isEmpty()) {
                return ApiResponse.badRequest("主要作物不能为空");
            }
            if (field.getPlantingCycle() == null || field.getPlantingCycle().trim().isEmpty()) {
                return ApiResponse.badRequest("种植周期不能为空");
            }
            if (field.getSubsidyStatus() == null || field.getSubsidyStatus().trim().isEmpty()) {
                return ApiResponse.badRequest("补贴状态不能为空");
            }

            boolean result = fieldService.createField(field);
            if (result) {
                return ApiResponse.success("创建成功", true);
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 更新农田信息
     */
    @PutMapping("/{id}")
    public ApiResponse<Boolean> updateField(@PathVariable Long id, @RequestBody Field field) {
        try {
            field.setId(id);
            boolean result = fieldService.updateField(field);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除农田
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deleteField(@PathVariable Long id) {
        try {
            boolean result = fieldService.deleteField(id);
            if (result) {
                return ApiResponse.success("删除成功", true);
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 批量删除农田
     */
    @PostMapping("/batch-delete")
    public ApiResponse<Boolean> batchDeleteFields(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            if (ids == null || ids.isEmpty()) {
                return ApiResponse.badRequest("请选择要删除的农田");
            }
            boolean result = fieldService.batchDeleteFields(ids);
            if (result) {
                return ApiResponse.success("批量删除成功", true);
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    /**
     * 更新农田补贴状态
     */
    @PutMapping("/{id}/subsidy-status")
    public ApiResponse<Boolean> updateFieldSubsidyStatus(
            @PathVariable Long id, 
            @RequestBody Map<String, String> request) {
        try {
            String subsidyStatus = request.get("subsidyStatus");
            if (subsidyStatus == null || subsidyStatus.trim().isEmpty()) {
                return ApiResponse.badRequest("补贴状态不能为空");
            }
            boolean result = fieldService.updateFieldSubsidyStatus(id, subsidyStatus);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 更新农田土壤墒情
     */
    @PutMapping("/{id}/soil-moisture")
    public ApiResponse<Boolean> updateFieldSoilMoisture(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> request) {
        try {
            Object soilMoistureObj = request.get("soilMoisture");
            if (soilMoistureObj == null) {
                return ApiResponse.badRequest("土壤墒情不能为空");
            }
            boolean result = fieldService.updateFieldSoilMoisture(id, soilMoistureObj);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 更新农田巡查记录
     */
    @PutMapping("/{id}/inspection")
    public ApiResponse<Boolean> updateFieldInspection(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> inspectionData) {
        try {
            boolean result = fieldService.updateFieldInspection(id, inspectionData);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getFieldStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = fieldService.getFieldStatistics(villageId);
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田总览统计
     */
    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> getFieldOverview(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> overview = fieldService.getFieldOverview(villageId);
            return ApiResponse.success("查询成功", overview);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取土地类型统计
     */
    @GetMapping("/land-type-statistics")
    public ApiResponse<Map<String, Object>> getLandTypeStatistics() {
        try {
            Map<String, Object> statistics = fieldService.getLandTypeStatistics();
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取作物种植统计
     */
    @GetMapping("/crop-statistics")
    public ApiResponse<Map<String, Object>> getCropStatistics() {
        try {
            Map<String, Object> statistics = fieldService.getCropStatistics();
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取补贴状态统计
     */
    @GetMapping("/subsidy-statistics")
    public ApiResponse<Map<String, Object>> getSubsidyStatistics() {
        try {
            Map<String, Object> statistics = fieldService.getSubsidyStatistics();
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取村庄农田分布统计
     */
    @GetMapping("/village-distribution")
    public ApiResponse<Map<String, Object>> getVillageFieldDistribution() {
        try {
            Map<String, Object> distribution = fieldService.getVillageFieldDistribution();
            return ApiResponse.success("查询成功", distribution);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田面积统计
     */
    @GetMapping("/area-statistics")
    public ApiResponse<Map<String, Object>> getFieldAreaStatistics() {
        try {
            Map<String, Object> statistics = fieldService.getFieldAreaStatistics();
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 批量导入农田数据
     */
    @PostMapping("/import")
    public ApiResponse<Map<String, Object>> importFields(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ApiResponse.badRequest("请选择要导入的文件");
            }
            Map<String, Object> result = fieldService.importFields(file);
            return ApiResponse.success("导入成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导入失败：" + e.getMessage());
        }
    }

    /**
     * 导出农田数据
     */
    @GetMapping("/export")
    public ApiResponse<byte[]> exportFields(@RequestParam(required = false) Map<String, Object> params) {
        try {
            byte[] data = fieldService.exportFields(params);
            return ApiResponse.success("导出成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 导出补贴农田数据
     */
    @GetMapping("/export-subsidy")
    public ApiResponse<byte[]> exportSubsidyFields(@RequestParam(required = false) Map<String, Object> params) {
        try {
            byte[] data = fieldService.exportSubsidyFields(params);
            return ApiResponse.success("导出成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田责任农民信息
     */
    @GetMapping("/{id}/farmer")
    public ApiResponse<Map<String, Object>> getFieldFarmer(@PathVariable Long id) {
        try {
            Map<String, Object> farmer = fieldService.getFieldFarmer(id);
            return ApiResponse.success("查询成功", farmer);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田所属村庄信息
     */
    @GetMapping("/{id}/village")
    public ApiResponse<Map<String, Object>> getFieldVillage(@PathVariable Long id) {
        try {
            Map<String, Object> village = fieldService.getFieldVillage(id);
            return ApiResponse.success("查询成功", village);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田监测设备信息
     */
    @GetMapping("/{id}/monitor-device")
    public ApiResponse<Map<String, Object>> getFieldMonitorDevice(@PathVariable Long id) {
        try {
            Map<String, Object> device = fieldService.getFieldMonitorDevice(id);
            return ApiResponse.success("查询成功", device);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田种植历史
     */
    @GetMapping("/{id}/planting-history")
    public ApiResponse<List<Map<String, Object>>> getFieldPlantingHistory(@PathVariable Long id) {
        try {
            List<Map<String, Object>> history = fieldService.getFieldPlantingHistory(id);
            return ApiResponse.success("查询成功", history);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田施肥记录
     */
    @GetMapping("/{id}/fertilizer-records")
    public ApiResponse<List<Map<String, Object>>> getFieldFertilizerRecords(@PathVariable Long id) {
        try {
            List<Map<String, Object>> records = fieldService.getFieldFertilizerRecords(id);
            return ApiResponse.success("查询成功", records);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田灾害记录
     */
    @GetMapping("/{id}/disaster-records")
    public ApiResponse<List<Map<String, Object>>> getFieldDisasterRecords(@PathVariable Long id) {
        try {
            List<Map<String, Object>> records = fieldService.getFieldDisasterRecords(id);
            return ApiResponse.success("查询成功", records);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 农田土壤质量评估
     */
    @PostMapping("/{id}/assess-soil-quality")
    public ApiResponse<Map<String, Object>> assessFieldSoilQuality(@PathVariable Long id) {
        try {
            Map<String, Object> assessment = fieldService.assessFieldSoilQuality(id);
            return ApiResponse.success("评估成功", assessment);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("评估失败：" + e.getMessage());
        }
    }

    /**
     * 农田产量预测
     */
    @PostMapping("/{id}/predict-yield")
    public ApiResponse<Map<String, Object>> predictFieldYield(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> predictionData) {
        try {
            Map<String, Object> prediction = fieldService.predictFieldYield(id, predictionData);
            return ApiResponse.success("预测成功", prediction);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("预测失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田种植建议
     */
    @GetMapping("/{id}/planting-suggestions")
    public ApiResponse<List<Map<String, Object>>> getFieldPlantingSuggestions(@PathVariable Long id) {
        try {
            List<Map<String, Object>> suggestions = fieldService.getFieldPlantingSuggestions(id);
            return ApiResponse.success("查询成功", suggestions);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田灌溉建议
     */
    @GetMapping("/{id}/irrigation-suggestions")
    public ApiResponse<List<Map<String, Object>>> getFieldIrrigationSuggestions(@PathVariable Long id) {
        try {
            List<Map<String, Object>> suggestions = fieldService.getFieldIrrigationSuggestions(id);
            return ApiResponse.success("查询成功", suggestions);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取农田施肥建议
     */
    @GetMapping("/{id}/fertilizer-suggestions")
    public ApiResponse<List<Map<String, Object>>> getFieldFertilizerSuggestions(@PathVariable Long id) {
        try {
            List<Map<String, Object>> suggestions = fieldService.getFieldFertilizerSuggestions(id);
            return ApiResponse.success("查询成功", suggestions);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 农田病虫害预警
     */
    @GetMapping("/{id}/pest-warning")
    public ApiResponse<Map<String, Object>> getFieldPestWarning(@PathVariable Long id) {
        try {
            Map<String, Object> warning = fieldService.getFieldPestWarning(id);
            return ApiResponse.success("查询成功", warning);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 农田环境监测数据
     */
    @GetMapping("/{id}/environmental-data")
    public ApiResponse<Map<String, Object>> getFieldEnvironmentalData(@PathVariable Long id) {
        try {
            Map<String, Object> data = fieldService.getFieldEnvironmentalData(id);
            return ApiResponse.success("查询成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 农田补贴申请
     */
    @PostMapping("/{id}/apply-subsidy")
    public ApiResponse<Boolean> applyFieldSubsidy(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> subsidyData) {
        try {
            boolean result = fieldService.applyFieldSubsidy(id, subsidyData);
            if (result) {
                return ApiResponse.success("申请成功", true);
            } else {
                return ApiResponse.error("申请失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("申请失败：" + e.getMessage());
        }
    }

    /**
     * 农田流转申请
     */
    @PostMapping("/{id}/apply-transfer")
    public ApiResponse<Boolean> applyFieldTransfer(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> transferData) {
        try {
            boolean result = fieldService.applyFieldTransfer(id, transferData);
            if (result) {
                return ApiResponse.success("申请成功", true);
            } else {
                return ApiResponse.error("申请失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("申请失败：" + e.getMessage());
        }
    }
}
