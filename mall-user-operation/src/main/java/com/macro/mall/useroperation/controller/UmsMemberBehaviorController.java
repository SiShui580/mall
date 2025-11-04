package com.macro.mall.useroperation.controller;

import com.macro.mall.common.api.CommonPage;
import com.macro.mall.common.api.CommonResult;
import com.macro.mall.useroperation.model.UmsMemberBehavior;
import com.macro.mall.useroperation.service.UmsMemberBehaviorService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户行为记录Controller
 * Created by macro on 2024/5/20.
 */
@RestController
@Api(tags = "UmsMemberBehaviorController")
@Tag(name = "UmsMemberBehaviorController", description = "用户行为记录管理")
@RequestMapping("/behavior")
public class UmsMemberBehaviorController {

    @Autowired
    private UmsMemberBehaviorService behaviorService;

    @ApiOperation("记录用户行为")
    @RequestMapping(value = "/record", method = RequestMethod.POST)
    public CommonResult recordBehavior(@RequestBody UmsMemberBehavior behavior) {
        boolean success = behaviorService.recordBehavior(behavior);
        if (success) {
            return CommonResult.success(null);
        } else {
            return CommonResult.failed("记录失败");
        }
    }

    @ApiOperation("根据用户ID查询行为记录")
    @RequestMapping(value = "/member/{id}", method = RequestMethod.GET)
    public CommonResult<CommonPage<UmsMemberBehavior>> listByMemberId(@PathVariable Long id, Pageable pageable) {
        List<UmsMemberBehavior> behaviorList = behaviorService.listByMemberId(id, pageable);
        return CommonResult.success(CommonPage.restPage(behaviorList));
    }

    @ApiOperation("根据行为类型查询记录")
    @RequestMapping(value = "/type/{type}", method = RequestMethod.GET)
    public CommonResult<CommonPage<UmsMemberBehavior>> listByBehaviorType(@PathVariable Integer type,
                                                                          @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                                                                          @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime,
                                                                          Pageable pageable) {
        List<UmsMemberBehavior> behaviorList = behaviorService.listByBehaviorType(type, startTime, endTime, pageable);
        return CommonResult.success(CommonPage.restPage(behaviorList));
    }

    @ApiOperation("根据时间范围查询记录")
    @RequestMapping(value = "/range", method = RequestMethod.GET)
    public CommonResult<CommonPage<UmsMemberBehavior>> listByTimeRange(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                                                                       @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime,
                                                                       Pageable pageable) {
        List<UmsMemberBehavior> behaviorList = behaviorService.listByTimeRange(startTime, endTime, pageable);
        return CommonResult.success(CommonPage.restPage(behaviorList));
    }

    @ApiOperation("按行为类型分组统计")
    @RequestMapping(value = "/stats/type", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> groupByBehaviorType(@RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                                                                       @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        List<Map<String, Object>> stats = behaviorService.groupByBehaviorType(startTime, endTime);
        return CommonResult.success(stats);
    }

    @ApiOperation("按小时分组统计行为数量")
    @RequestMapping(value = "/stats/hour", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> groupByHour(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        List<Map<String, Object>> stats = behaviorService.groupByHour(date);
        return CommonResult.success(stats);
    }

    @ApiOperation("查询用户最近的行为记录")
    @RequestMapping(value = "/recent/{id}", method = RequestMethod.GET)
    public CommonResult<List<UmsMemberBehavior>> getRecentBehavior(@PathVariable Long id,
                                                                   @RequestParam(defaultValue = "10") Integer limit) {
        List<UmsMemberBehavior> behaviorList = behaviorService.getRecentBehavior(id, limit);
        return CommonResult.success(behaviorList);
    }

    @ApiOperation("统计用户行为次数")
    @RequestMapping(value = "/count", method = RequestMethod.GET)
    public CommonResult<Integer> countBehavior(@RequestParam Long memberId,
                                               @RequestParam(required = false) Integer behaviorType,
                                               @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                                               @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        Integer count = behaviorService.countBehavior(memberId, behaviorType, startTime, endTime);
        return CommonResult.success(count);
    }
}