package com.macro.mall.portal.service;

import com.macro.mall.common.api.CommonPage;
import com.macro.mall.model.PmsProduct;
import com.macro.mall.portal.domain.AIC导购Response;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * AI导购服务接口
 * Created by macro on 2023/10/10.
 */
public interface AIC导购Service {
    /**
     * 根据用户ID获取个性化商品推荐
     */
    List<PmsProduct> getPersonalizedRecommendations(Long memberId, Integer pageNum, Integer pageSize);
    
    /**
     * 获取商品搭配建议
     */
    List<PmsProduct> getProductRecommendations(Long productId, Integer pageNum, Integer pageSize);
    
    /**
     * 处理用户咨询
     */
    AIC导购Response handleUserQuery(Long memberId, String query);
    
    /**
     * 处理售后咨询
     */
    AIC导购Response handleAfterSaleQuery(Long memberId, Long orderId, String query);
    
    /**
     * 获取用户浏览历史分析
     */
    String analyzeBrowseHistory(Long memberId);
}