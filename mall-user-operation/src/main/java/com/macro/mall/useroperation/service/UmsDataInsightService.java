package com.macro.mall.useroperation.service;

import com.macro.mall.useroperation.model.UmsDataInsight;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * 数据洞察Service
 * Created by macro on 2024/5/20.
 */
public interface UmsDataInsightService {
    /**
     * 创建数据洞察任务
     * @param insight 数据洞察信息
     * @return 创建结果
     */
    int create(UmsDataInsight insight);

    /**
     * 根据ID获取数据洞察
     * @param id 洞察ID
     * @return 数据洞察信息
     */
    UmsDataInsight getById(Long id);

    /**
     * 更新数据洞察
     * @param id 洞察ID
     * @param insight 数据洞察信息
     * @return 更新结果
     */
    int update(Long id, UmsDataInsight insight);

    /**
     * 删除数据洞察
     * @param id 洞察ID
     * @return 删除结果
     */
    int delete(Long id);

    /**
     * 批量删除数据洞察
     * @param ids 洞察ID列表
     * @return 删除结果
     */
    int batchDelete(List<Long> ids);

    /**
     * 分页获取数据洞察列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 数据洞察列表
     */
    PageInfo<UmsDataInsight> list(Integer pageNum, Integer pageSize);

    /**
     * 根据类型获取数据洞察列表
     * @param type 洞察类型
     * @return 数据洞察列表
     */
    List<UmsDataInsight> listByType(Integer type);

    /**
     * 根据状态获取数据洞察列表
     * @param status 洞察状态
     * @return 数据洞察列表
     */
    List<UmsDataInsight> listByStatus(Integer status);

    /**
     * 根据用户ID获取数据洞察列表
     * @param userId 用户ID
     * @return 数据洞察列表
     */
    List<UmsDataInsight> listByUserId(Long userId);

    /**
     * 执行数据洞察任务
     * @param id 洞察ID
     * @return 执行结果
     */
    boolean execute(Long id);

    /**
     * 生成用户行为洞察
     * @param userId 用户ID
     * @param days 天数
     * @return 洞察结果
     */
    Map<String, Object> generateUserBehaviorInsight(Long userId, Integer days);

    /**
     * 生成用户画像洞察
     * @param userId 用户ID
     * @return 洞察结果
     */
    Map<String, Object> generateUserProfileInsight(Long userId);

    /**
     * 生成销售数据分析
     * @param days 天数
     * @return 分析结果
     */
    Map<String, Object> generateSalesAnalysis(Integer days);

    /**
     * 生成产品数据分析
     * @param days 天数
     * @return 分析结果
     */
    Map<String, Object> generateProductAnalysis(Integer days);

    /**
     * 生成营销活动分析
     * @param activityId 活动ID
     * @return 分析结果
     */
    Map<String, Object> generateMarketingActivityAnalysis(Long activityId);

    /**
     * 获取用户行为趋势
     * @param userId 用户ID
     * @param days 天数
     * @return 行为趋势数据
     */
    List<Map<String, Object>> getUserBehaviorTrend(Long userId, Integer days);

    /**
     * 获取用户行为分布
     * @param userId 用户ID
     * @param days 天数
     * @return 行为分布数据
     */
    Map<String, Object> getUserBehaviorDistribution(Long userId, Integer days);

    /**
     * 获取用户生命周期分析
     * @param days 天数
     * @return 生命周期分析数据
     */
    Map<String, Object> getUserLifecycleAnalysis(Integer days);

    /**
     * 获取用户分群分析
     * @param days 天数
     * @return 用户分群分析数据
     */
    List<Map<String, Object>> getUserSegmentationAnalysis(Integer days);
}