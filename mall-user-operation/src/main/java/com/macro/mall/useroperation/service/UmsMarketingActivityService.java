package com.macro.mall.useroperation.service;

import com.macro.mall.useroperation.model.UmsMarketingActivity;
import com.macro.mall.useroperation.model.UmsMarketingActivityRule;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * 营销活动Service
 * Created by macro on 2024/5/20.
 */
public interface UmsMarketingActivityService {
    /**
     * 创建营销活动
     * @param activity 营销活动信息
     * @return 创建结果
     */
    int create(UmsMarketingActivity activity);

    /**
     * 根据ID获取营销活动
     * @param id 活动ID
     * @return 营销活动信息
     */
    UmsMarketingActivity getById(Long id);

    /**
     * 更新营销活动
     * @param id 活动ID
     * @param activity 营销活动信息
     * @return 更新结果
     */
    int update(Long id, UmsMarketingActivity activity);

    /**
     * 删除营销活动
     * @param id 活动ID
     * @return 删除结果
     */
    int delete(Long id);

    /**
     * 批量删除营销活动
     * @param ids 活动ID列表
     * @return 删除结果
     */
    int batchDelete(List<Long> ids);

    /**
     * 分页获取营销活动列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 营销活动列表
     */
    PageInfo<UmsMarketingActivity> list(Integer pageNum, Integer pageSize);

    /**
     * 根据状态获取营销活动列表
     * @param status 活动状态
     * @return 营销活动列表
     */
    List<UmsMarketingActivity> listByStatus(Integer status);

    /**
     * 根据时间范围获取营销活动列表
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 营销活动列表
     */
    List<UmsMarketingActivity> listByTimeRange(String startTime, String endTime);

    /**
     * 根据类型获取营销活动列表
     * @param type 活动类型
     * @return 营销活动列表
     */
    List<UmsMarketingActivity> listByType(Integer type);

    /**
     * 启用营销活动
     * @param id 活动ID
     * @return 启用结果
     */
    int enable(Long id);

    /**
     * 禁用营销活动
     * @param id 活动ID
     * @return 禁用结果
     */
    int disable(Long id);

    /**
     * 取消营销活动
     * @param id 活动ID
     * @return 取消结果
     */
    int cancel(Long id);

    /**
     * 触发营销活动执行
     * @param id 活动ID
     * @param memberId 用户ID
     * @return 执行结果
     */
    boolean execute(Long id, Long memberId);

    /**
     * 执行营销活动规则
     * @param activity 营销活动信息
     * @param memberId 用户ID
     * @return 执行结果
     */
    boolean executeRule(UmsMarketingActivity activity, Long memberId);

    /**
     * 获取营销活动效果统计
     * @param id 活动ID
     * @return 效果统计信息
     */
    Map<String, Object> getEffectStatistics(Long id);

    /**
     * 获取营销活动效果趋势
     * @param id 活动ID
     * @param days 天数
     * @return 效果趋势信息
     */
    List<Map<String, Object>> getEffectTrend(Long id, Integer days);

    /**
     * 获取营销活动规则
     * @param activityId 活动ID
     * @return 活动规则列表
     */
    List<UmsMarketingActivityRule> getRules(Long activityId);

    /**
     * 根据类型获取营销活动规则
     * @param activityId 活动ID
     * @param type 规则类型
     * @return 活动规则列表
     */
    List<UmsMarketingActivityRule> getRulesByType(Long activityId, Integer type);

    /**
     * 添加营销活动规则
     * @param rule 活动规则信息
     * @return 添加结果
     */
    int addRule(UmsMarketingActivityRule rule);

    /**
     * 批量添加营销活动规则
     * @param rules 活动规则信息列表
     * @return 添加结果
     */
    int batchAddRules(List<UmsMarketingActivityRule> rules);

    /**
     * 删除营销活动规则
     * @param id 规则ID
     * @return 删除结果
     */
    int deleteRule(Long id);

    /**
     * 批量删除营销活动规则
     * @param ids 规则ID列表
     * @return 删除结果
     */
    int batchDeleteRules(List<Long> ids);

    /**
     * 更新营销活动规则
     * @param id 规则ID
     * @param rule 活动规则信息
     * @return 更新结果
     */
    int updateRule(Long id, UmsMarketingActivityRule rule);
}