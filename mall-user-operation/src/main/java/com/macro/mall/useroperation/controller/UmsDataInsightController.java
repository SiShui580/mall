package com.macro.mall.useroperation.controller;

import com.macro.mall.common.api.CommonResult;
import com.macro.mall.useroperation.model.UmsDataInsight;
import com.macro.mall.useroperation.service.UmsDataInsightService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 数据洞察Controller
 * Created by macro on 2024/5/20.
 */
@RestController
@Api(tags = "UmsDataInsightController")
@Tag(name = "UmsDataInsightController", description = "数据洞察管理")
@RequestMapping("/data-insight")
public class UmsDataInsightController {

    @Autowired
    private UmsDataInsightService insightService;

    @ApiOperation("创建数据洞察任务")
    @RequestMapping(value = "/create", method = RequestMethod.POST)
    public CommonResult create(@RequestBody UmsDataInsight insight) {
        int count = insightService.create(insight);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("根据ID获取数据洞察")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public CommonResult<UmsDataInsight> getById(@PathVariable Long id) {
        UmsDataInsight insight = insightService.getById(id);
        return CommonResult.success(insight);
    }

    @ApiOperation("更新数据洞察")
    @RequestMapping(value = "/update/{id}", method = RequestMethod.POST)
    public CommonResult update(@PathVariable Long id, @RequestBody UmsDataInsight insight) {
        int count = insightService.update(id, insight);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("删除数据洞察")
    @RequestMapping(value = "/delete/{id}", method = RequestMethod.POST)
    public CommonResult delete(@PathVariable Long id) {
        int count = insightService.delete(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("批量删除数据洞察")
    @RequestMapping(value = "/batch/delete", method = RequestMethod.POST)
    public CommonResult batchDelete(@RequestParam List<Long> ids) {
        int count = insightService.batchDelete(ids);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("分页获取数据洞察列表")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public CommonResult<PageInfo<UmsDataInsight>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                                         @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<UmsDataInsight> pageInfo = insightService.list(pageNum, pageSize);
        return CommonResult.success(pageInfo);
    }

    @ApiOperation("根据类型获取数据洞察列表")
    @RequestMapping(value = "/listByType", method = RequestMethod.GET)
    public CommonResult<List<UmsDataInsight>> listByType(@RequestParam Integer type) {
        List<UmsDataInsight> insights = insightService.listByType(type);
        return CommonResult.success(insights);
    }

    @ApiOperation("根据状态获取数据洞察列表")
    @RequestMapping(value = "/listByStatus", method = RequestMethod.GET)
    public CommonResult<List<UmsDataInsight>> listByStatus(@RequestParam Integer status) {
        List<UmsDataInsight> insights = insightService.listByStatus(status);
        return CommonResult.success(insights);
    }

    @ApiOperation("根据用户ID获取数据洞察列表")
    @RequestMapping(value = "/listByUserId", method = RequestMethod.GET)
    public CommonResult<List<UmsDataInsight>> listByUserId(@RequestParam Long userId) {
        List<UmsDataInsight> insights = insightService.listByUserId(userId);
        return CommonResult.success(insights);
    }

    @ApiOperation("执行数据洞察任务")
    @RequestMapping(value = "/execute/{id}", method = RequestMethod.POST)
    public CommonResult execute(@PathVariable Long id) {
        boolean success = insightService.execute(id);
        if (success) {
            return CommonResult.success(null, "洞察执行成功");
        } else {
            return CommonResult.failed("洞察执行失败");
        }
    }

    @ApiOperation("生成用户行为洞察")
    @RequestMapping(value = "/generate/user-behavior", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> generateUserBehaviorInsight(@RequestParam Long userId,
                                                                         @RequestParam(defaultValue = "30") Integer days) {
        Map<String, Object> insight = insightService.generateUserBehaviorInsight(userId, days);
        return CommonResult.success(insight);
    }

    @ApiOperation("生成用户画像洞察")
    @RequestMapping(value = "/generate/user-profile", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> generateUserProfileInsight(@RequestParam Long userId) {
        Map<String, Object> insight = insightService.generateUserProfileInsight(userId);
        return CommonResult.success(insight);
    }

    @ApiOperation("生成销售数据分析")
    @RequestMapping(value = "/generate/sales-analysis", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> generateSalesAnalysis(@RequestParam(defaultValue = "30") Integer days) {
        Map<String, Object> analysis = insightService.generateSalesAnalysis(days);
        return CommonResult.success(analysis);
    }

    @ApiOperation("生成产品数据分析")
    @RequestMapping(value = "/generate/product-analysis", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> generateProductAnalysis(@RequestParam(defaultValue = "30") Integer days) {
        Map<String, Object> analysis = insightService.generateProductAnalysis(days);
        return CommonResult.success(analysis);
    }

    @ApiOperation("生成营销活动分析")
    @RequestMapping(value = "/generate/marketing-analysis", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> generateMarketingActivityAnalysis(@RequestParam Long activityId) {
        Map<String, Object> analysis = insightService.generateMarketingActivityAnalysis(activityId);
        return CommonResult.success(analysis);
    }

    @ApiOperation("获取用户行为趋势")
    @RequestMapping(value = "/trend/user-behavior", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> getUserBehaviorTrend(@RequestParam Long userId,
                                                                         @RequestParam(defaultValue = "30") Integer days) {
        List<Map<String, Object>> trend = insightService.getUserBehaviorTrend(userId, days);
        return CommonResult.success(trend);
    }

    @ApiOperation("获取用户行为分布")
    @RequestMapping(value = "/distribution/user-behavior", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> getUserBehaviorDistribution(@RequestParam Long userId,
                                                                         @RequestParam(defaultValue = "30") Integer days) {
        Map<String, Object> distribution = insightService.getUserBehaviorDistribution(userId, days);
        return CommonResult.success(distribution);
    }

    @ApiOperation("获取用户生命周期分析")
    @RequestMapping(value = "/analysis/user-lifecycle", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> getUserLifecycleAnalysis(@RequestParam(defaultValue = "30") Integer days) {
        Map<String, Object> analysis = insightService.getUserLifecycleAnalysis(days);
        return CommonResult.success(analysis);
    }

    @ApiOperation("获取用户分群分析")
    @RequestMapping(value = "/analysis/user-segmentation", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> getUserSegmentationAnalysis(@RequestParam(defaultValue = "30") Integer days) {
        List<Map<String, Object>> segments = insightService.getUserSegmentationAnalysis(days);
        return CommonResult.success(segments);
    }
}