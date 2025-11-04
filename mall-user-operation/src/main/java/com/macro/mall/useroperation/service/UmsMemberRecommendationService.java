package com.macro.mall.useroperation.service;

import com.macro.mall.useroperation.model.UmsMemberRecommendation;
import com.macro.mall.model.PmsProduct;

import java.util.List;
import java.util.Map;

/**
 * 用户推荐Service
 * Created by macro on 2024/5/20.
 */
public interface UmsMemberRecommendationService {
    /**
     * 获取用户推荐列表
     * @param memberId 用户ID
     * @param recommendType 推荐类型
     * @return 用户推荐记录
     */
    UmsMemberRecommendation getRecommendation(Long memberId, Integer recommendType);

    /**
     * 获取用户所有推荐记录
     * @param memberId 用户ID
     * @return 用户推荐记录列表
     */
    List<UmsMemberRecommendation> getAllRecommendations(Long memberId);

    /**
     * 更新用户推荐结果
     * @param recommendation 用户推荐记录
     * @return 更新是否成功
     */
    boolean updateRecommendation(UmsMemberRecommendation recommendation);

    /**
     * 批量更新用户推荐结果
     * @param recommendations 用户推荐记录列表
     * @return 更新是否成功
     */
    boolean batchUpdateRecommendations(List<UmsMemberRecommendation> recommendations);

    /**
     * 生成用户推荐
     * @param memberId 用户ID
     * @param recommendType 推荐类型
     * @return 推荐是否成功
     */
    boolean generateRecommendation(Long memberId, Integer recommendType);

    /**
     * 批量生成用户推荐
     * @param recommendType 推荐类型
     * @return 推荐是否成功
     */
    boolean batchGenerateRecommendations(Integer recommendType);

    /**
     * 获取推荐商品列表
     * @param memberId 用户ID
     * @param recommendType 推荐类型
     * @param limit 商品数量
     * @return 商品列表
     */
    List<PmsProduct> getRecommendProducts(Long memberId, Integer recommendType, Integer limit);

    /**
     * 查询推荐类型统计
     * @return 统计结果（推荐类型 -> 数量）
     */
    List<Map<String, Object>> getRecommendationStats();
}