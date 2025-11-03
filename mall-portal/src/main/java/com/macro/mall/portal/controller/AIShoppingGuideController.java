package com.macro.mall.portal.controller;

import com.macro.mall.common.api.CommonResult;
import com.macro.mall.model.PmsProduct;
import com.macro.mall.portal.domain.AIShoppingGuideResponse;
import com.macro.mall.portal.service.AIShoppingGuideService;
import com.macro.mall.portal.service.UmsMemberService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI导购控制器
 * Created by macro on 2023/10/10.
 */
@Controller
@Api(tags = "AIShoppingGuideController")
@Tag(name = "AIShoppingGuideController", description = "AI导购服务")
@RequestMapping("/ai-shopping-guide")
public class AIShoppingGuideController {
    @Autowired
    private AIShoppingGuideService aiShoppingGuideService;
    @Autowired
    private UmsMemberService memberService;

    @ApiOperation("获取个性化商品推荐")
    @RequestMapping(value = "/personalized-recommendations", method = RequestMethod.GET)
    @ResponseBody
    public CommonResult<List<PmsProduct>> getPersonalizedRecommendations(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        Long memberId = memberService.getCurrentMember().getId();
        List<PmsProduct> productList = aiShoppingGuideService.getPersonalizedRecommendations(memberId, pageNum, pageSize);
        return CommonResult.success(productList);
    }

    @ApiOperation("获取商品搭配建议")
    @RequestMapping(value = "/product-recommendations/{productId}", method = RequestMethod.GET)
    @ResponseBody
    public CommonResult<List<PmsProduct>> getProductRecommendations(
            @PathVariable Long productId,
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        List<PmsProduct> productList = aiShoppingGuideService.getProductRecommendations(productId, pageNum, pageSize);
        return CommonResult.success(productList);
    }

    @ApiOperation("处理用户咨询")
    @RequestMapping(value = "/handle-query", method = RequestMethod.POST)
    @ResponseBody
    public CommonResult<AIShoppingGuideResponse> handleUserQuery(
            @RequestParam String query) {
        Long memberId = memberService.getCurrentMember().getId();
        AIShoppingGuideResponse response = aiShoppingGuideService.handleUserQuery(memberId, query);
        return CommonResult.success(response);
    }

    @ApiOperation("处理售后咨询")
    @RequestMapping(value = "/handle-after-sale-query", method = RequestMethod.POST)
    @ResponseBody
    public CommonResult<AIShoppingGuideResponse> handleAfterSaleQuery(
            @RequestParam Long orderId,
            @RequestParam String query) {
        Long memberId = memberService.getCurrentMember().getId();
        AIShoppingGuideResponse response = aiShoppingGuideService.handleAfterSaleQuery(memberId, orderId, query);
        return CommonResult.success(response);
    }

    @ApiOperation("获取浏览历史分析")
    @RequestMapping(value = "/browse-history-analysis", method = RequestMethod.GET)
    @ResponseBody
    public CommonResult<String> getBrowseHistoryAnalysis() {
        Long memberId = memberService.getCurrentMember().getId();
        String analysis = aiShoppingGuideService.analyzeBrowseHistory(memberId);
        return CommonResult.success(analysis);
    }
}