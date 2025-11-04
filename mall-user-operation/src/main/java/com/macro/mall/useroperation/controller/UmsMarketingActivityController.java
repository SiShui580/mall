package com.macro.mall.useroperation.controller;

import com.macro.mall.common.api.CommonResult;
import com.macro.mall.useroperation.model.UmsMarketingActivity;
import com.macro.mall.useroperation.model.UmsMarketingActivityRule;
import com.macro.mall.useroperation.service.UmsMarketingActivityService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 营销活动Controller
 * Created by macro on 2024/5/20.
 */
@RestController
@Api(tags = "UmsMarketingActivityController")
@Tag(name = "UmsMarketingActivityController", description = "营销活动管理")
@RequestMapping("/marketing-activity")
public class UmsMarketingActivityController {

    @Autowired
    private UmsMarketingActivityService activityService;

    @ApiOperation("创建营销活动")
    @RequestMapping(value = "/create", method = RequestMethod.POST)
    public CommonResult create(@RequestBody UmsMarketingActivity activity) {
        int count = activityService.create(activity);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("根据ID获取营销活动")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public CommonResult<UmsMarketingActivity> getById(@PathVariable Long id) {
        UmsMarketingActivity activity = activityService.getById(id);
        return CommonResult.success(activity);
    }

    @ApiOperation("更新营销活动")
    @RequestMapping(value = "/update/{id}", method = RequestMethod.POST)
    public CommonResult update(@PathVariable Long id, @RequestBody UmsMarketingActivity activity) {
        int count = activityService.update(id, activity);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("删除营销活动")
    @RequestMapping(value = "/delete/{id}", method = RequestMethod.POST)
    public CommonResult delete(@PathVariable Long id) {
        int count = activityService.delete(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("批量删除营销活动")
    @RequestMapping(value = "/batch/delete", method = RequestMethod.POST)
    public CommonResult batchDelete(@RequestParam List<Long> ids) {
        int count = activityService.batchDelete(ids);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("分页获取营销活动列表")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public CommonResult<PageInfo<UmsMarketingActivity>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<UmsMarketingActivity> pageInfo = activityService.list(pageNum, pageSize);
        return CommonResult.success(pageInfo);
    }

    @ApiOperation("根据状态获取营销活动列表")
    @RequestMapping(value = "/listByStatus", method = RequestMethod.GET)
    public CommonResult<List<UmsMarketingActivity>> listByStatus(@RequestParam Integer status) {
        List<UmsMarketingActivity> activities = activityService.listByStatus(status);
        return CommonResult.success(activities);
    }

    @ApiOperation("根据时间范围获取营销活动列表")
    @RequestMapping(value = "/listByTimeRange", method = RequestMethod.GET)
    public CommonResult<List<UmsMarketingActivity>> listByTimeRange(@RequestParam String startTime,
                                                                   @RequestParam String endTime) {
        List<UmsMarketingActivity> activities = activityService.listByTimeRange(startTime, endTime);
        return CommonResult.success(activities);
    }

    @ApiOperation("根据类型获取营销活动列表")
    @RequestMapping(value = "/listByType", method = RequestMethod.GET)
    public CommonResult<List<UmsMarketingActivity>> listByType(@RequestParam Integer type) {
        List<UmsMarketingActivity> activities = activityService.listByType(type);
        return CommonResult.success(activities);
    }

    @ApiOperation("启用营销活动")
    @RequestMapping(value = "/enable/{id}", method = RequestMethod.POST)
    public CommonResult enable(@PathVariable Long id) {
        int count = activityService.enable(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("禁用营销活动")
    @RequestMapping(value = "/disable/{id}", method = RequestMethod.POST)
    public CommonResult disable(@PathVariable Long id) {
        int count = activityService.disable(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("取消营销活动")
    @RequestMapping(value = "/cancel/{id}", method = RequestMethod.POST)
    public CommonResult cancel(@PathVariable Long id) {
        int count = activityService.cancel(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("触发营销活动执行")
    @RequestMapping(value = "/execute/{id}", method = RequestMethod.POST)
    public CommonResult execute(@PathVariable Long id, @RequestParam Long memberId) {
        boolean success = activityService.execute(id, memberId);
        if (success) {
            return CommonResult.success(null, "活动执行成功");
        } else {
            return CommonResult.failed("活动执行失败");
        }
    }

    @ApiOperation("获取营销活动效果统计")
    @RequestMapping(value = "/stats/{id}", method = RequestMethod.GET)
    public CommonResult<Map<String, Object>> getEffectStatistics(@PathVariable Long id) {
        Map<String, Object> statistics = activityService.getEffectStatistics(id);
        return CommonResult.success(statistics);
    }

    @ApiOperation("获取营销活动效果趋势")
    @RequestMapping(value = "/trend/{id}", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> getEffectTrend(@PathVariable Long id,
                                                                 @RequestParam(defaultValue = "7") Integer days) {
        List<Map<String, Object>> trend = activityService.getEffectTrend(id, days);
        return CommonResult.success(trend);
    }

    @ApiOperation("获取营销活动规则")
    @RequestMapping(value = "/rules/{activityId}", method = RequestMethod.GET)
    public CommonResult<List<UmsMarketingActivityRule>> getRules(@PathVariable Long activityId) {
        List<UmsMarketingActivityRule> rules = activityService.getRules(activityId);
        return CommonResult.success(rules);
    }

    @ApiOperation("根据类型获取营销活动规则")
    @RequestMapping(value = "/rules/type/{activityId}", method = RequestMethod.GET)
    public CommonResult<List<UmsMarketingActivityRule>> getRulesByType(@PathVariable Long activityId,
                                                                       @RequestParam Integer type) {
        List<UmsMarketingActivityRule> rules = activityService.getRulesByType(activityId, type);
        return CommonResult.success(rules);
    }

    @ApiOperation("添加营销活动规则")
    @RequestMapping(value = "/rule/add", method = RequestMethod.POST)
    public CommonResult addRule(@RequestBody UmsMarketingActivityRule rule) {
        int count = activityService.addRule(rule);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("批量添加营销活动规则")
    @RequestMapping(value = "/rule/batch/add", method = RequestMethod.POST)
    public CommonResult batchAddRules(@RequestBody List<UmsMarketingActivityRule> rules) {
        int count = activityService.batchAddRules(rules);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("删除营销活动规则")
    @RequestMapping(value = "/rule/delete/{id}", method = RequestMethod.POST)
    public CommonResult deleteRule(@PathVariable Long id) {
        int count = activityService.deleteRule(id);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("批量删除营销活动规则")
    @RequestMapping(value = "/rule/batch/delete", method = RequestMethod.POST)
    public CommonResult batchDeleteRules(@RequestParam List<Long> ids) {
        int count = activityService.batchDeleteRules(ids);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }

    @ApiOperation("更新营销活动规则")
    @RequestMapping(value = "/rule/update/{id}", method = RequestMethod.POST)
    public CommonResult updateRule(@PathVariable Long id, @RequestBody UmsMarketingActivityRule rule) {
        int count = activityService.updateRule(id, rule);
        if (count > 0) {
            return CommonResult.success(count);
        } else {
            return CommonResult.failed();
        }
    }
}