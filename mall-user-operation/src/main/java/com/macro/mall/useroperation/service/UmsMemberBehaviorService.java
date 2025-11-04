package com.macro.mall.useroperation.service;

import com.macro.mall.useroperation.model.UmsMemberBehavior;
import org.springframework.data.domain.Pageable;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户行为记录Service
 * Created by macro on 2024/5/20.
 */
public interface UmsMemberBehaviorService {
    /**
     * 记录用户行为
     * @param behavior 用户行为记录
     * @return 记录是否成功
     */
    boolean recordBehavior(UmsMemberBehavior behavior);

    /**
     * 根据用户ID查询行为记录
     * @param memberId 用户ID
     * @param pageable 分页参数
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> listByMemberId(Long memberId, Pageable pageable);

    /**
     * 根据行为类型查询记录
     * @param behaviorType 行为类型
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页参数
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> listByBehaviorType(Integer behaviorType, Date startTime, Date endTime, Pageable pageable);

    /**
     * 根据时间范围查询记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页参数
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> listByTimeRange(Date startTime, Date endTime, Pageable pageable);

    /**
     * 按行为类型分组统计
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果（行为类型 -> 数量）
     */
    List<Map<String, Object>> groupByBehaviorType(Date startTime, Date endTime);

    /**
     * 按小时分组统计行为数量
     * @param date 日期
     * @return 统计结果（小时 -> 数量）
     */
    List<Map<String, Object>> groupByHour(Date date);

    /**
     * 查询用户最近的行为记录
     * @param memberId 用户ID
     * @param limit 查询数量
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> getRecentBehavior(Long memberId, Integer limit);

    /**
     * 统计用户行为次数
     * @param memberId 用户ID
     * @param behaviorType 行为类型
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 行为次数
     */
    Integer countBehavior(Long memberId, Integer behaviorType, Date startTime, Date endTime);
}