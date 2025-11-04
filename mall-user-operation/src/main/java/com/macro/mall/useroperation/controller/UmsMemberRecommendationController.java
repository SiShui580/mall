package com.macro.mall.useroperation.controller;

import com.macro.mall.common.api.CommonResult;
import com.macro.mall.useroperation.model.UmsMemberRecommendation;
import com.macro.mall.useroperation.service.UmsMemberRecommendationService;
import com.macro.mall.model.PmsProduct;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 用户推荐Controller
 * Created by macro on 2024/5/20.
 */
@RestController
@Api(tags = "UmsMemberRecommendationController")
@Tag(name = "UmsMemberRecommendationController", description = "用户推荐管理")
@RequestMapping("/recommendation")
public class UmsMemberRecommendationController {

    @Autowired
    private UmsMemberRecommendationService recommendationService;

    @ApiOperation("获取用户推荐列表")
    @RequestMapping(value = "/{memberId}", method = RequestMethod.GET)
    public CommonResult<List<UmsMemberRecommendation>> getRecommendations(@PathVariable Long memberId) {
        List<UmsMemberRecommendation> recommendations = recommendationService.getAllRecommendations(memberId);
        return CommonResult.success(recommendations);
    }

    @ApiOperation("获取用户推荐商品列表")
    @RequestMapping(value = "/products/{memberId}", method = RequestMethod.GET)
    public CommonResult<List<PmsProduct>> getRecommendProducts(@PathVariable Long memberId,
                                                               @RequestParam(defaultValue = "4") Integer recommendType,
                                                               @RequestParam(defaultValue = "10") Integer limit) {
        List<PmsProduct> products = recommendationService.getRecommendProducts(memberId, recommendType, limit);
        return CommonResult.success(products);
    }

    @ApiOperation("生成用户推荐")
    @RequestMapping(value = "/generate/{memberId}", method = RequestMethod.POST)
    public CommonResult generateRecommendation(@PathVariable Long memberId,
                                               @RequestParam(defaultValue = "4") Integer recommendType) {
        boolean success = recommendationService.generateRecommendation(memberId, recommendType);
        if (success) {
            return CommonResult.success(null, "推荐生成成功");
        } else {
            return CommonResult.failed("推荐生成失败");
        }
    }

    @ApiOperation("批量生成用户推荐")
    @RequestMapping(value = "/batch/generate", method = RequestMethod.POST)
    public CommonResult batchGenerateRecommendations(@RequestParam(defaultValue = "4") Integer recommendType) {
        boolean success = recommendationService.batchGenerateRecommendations(recommendType);
        if (success) {
            return CommonResult.success(null, "批量推荐生成成功");
        } else {
            return CommonResult.failed("批量推荐生成失败");
        }
    }

    @ApiOperation("查询推荐类型统计")
    @RequestMapping(value = "/stats", method = RequestMethod.GET)
    public CommonResult<List<Map<String, Object>>> getRecommendationStats() {
        List<Map<String, Object>> stats = recommendationService.getRecommendationStats();
        return CommonResult.success(stats);
    }
}