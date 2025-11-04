package com.macro.mall.useroperation.mapper;

import com.macro.mall.useroperation.model.UmsMemberBehavior;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户行为记录Mapper
 * Created by macro on 2024/5/20.
 */
public interface UmsMemberBehaviorMapper {
    /**
     * 插入用户行为记录
     * @param behavior 用户行为记录
     * @return 插入数量
     */
    int insert(UmsMemberBehavior behavior);

    /**
     * 根据用户ID查询行为记录
     * @param memberId 用户ID
     * @param pageSize 分页大小
     * @param pageNum 分页页码
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> selectByMemberId(@Param("memberId") Long memberId, 
                                             @Param("pageSize") Integer pageSize, 
                                             @Param("pageNum") Integer pageNum);

    /**
     * 根据行为类型查询记录
     * @param behaviorType 行为类型
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageSize 分页大小
     * @param pageNum 分页页码
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> selectByBehaviorType(@Param("behaviorType") Integer behaviorType, 
                                                 @Param("startTime") Date startTime, 
                                                 @Param("endTime") Date endTime, 
                                                 @Param("pageSize") Integer pageSize, 
                                                 @Param("pageNum") Integer pageNum);

    /**
     * 根据时间范围查询记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageSize 分页大小
     * @param pageNum 分页页码
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> selectByTimeRange(@Param("startTime") Date startTime, 
                                              @Param("endTime") Date endTime, 
                                              @Param("pageSize") Integer pageSize, 
                                              @Param("pageNum") Integer pageNum);

    /**
     * 按行为类型分组统计
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果（行为类型 -> 数量）
     */
    List<Map<String, Object>> selectGroupByBehaviorType(@Param("startTime") Date startTime, 
                                                        @Param("endTime") Date endTime);

    /**
     * 按小时分组统计行为数量
     * @param date 日期
     * @return 统计结果（小时 -> 数量）
     */
    List<Map<String, Object>> selectGroupByHour(@Param("date") Date date);

    /**
     * 查询用户最近的行为记录
     * @param memberId 用户ID
     * @param limit 查询数量
     * @return 用户行为记录列表
     */
    List<UmsMemberBehavior> selectRecentBehavior(@Param("memberId") Long memberId, 
                                                 @Param("limit") Integer limit);

    /**
     * 统计用户行为次数
     * @param memberId 用户ID
     * @param behaviorType 行为类型
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 行为次数
     */
    Integer countBehavior(@Param("memberId") Long memberId, 
                          @Param("behaviorType") Integer behaviorType, 
                          @Param("startTime") Date startTime, 
                          @Param("endTime") Date endTime);
}