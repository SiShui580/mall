package com.macro.mall.useroperation.mapper;

import com.macro.mall.useroperation.model.UmsMemberRecommendation;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 用户推荐Mapper
 * Created by macro on 2024/5/20.
 */
public interface UmsMemberRecommendationMapper {
    /**
     * 插入用户推荐记录
     * @param recommendation 用户推荐记录
     * @return 插入数量
     */
    int insert(UmsMemberRecommendation recommendation);

    /**
     * 根据用户ID查询推荐记录
     * @param memberId 用户ID
     * @param recommendType 推荐类型
     * @return 用户推荐记录
     */
    UmsMemberRecommendation selectByMemberIdAndType(@Param("memberId") Long memberId, 
                                                   @Param("recommendType") Integer recommendType);

    /**
     * 更新用户推荐记录
     * @param recommendation 用户推荐记录
     * @return 更新数量
     */
    int updateByMemberIdAndType(UmsMemberRecommendation recommendation);

    /**
     * 根据用户ID查询所有推荐记录
     * @param memberId 用户ID
     * @return 用户推荐记录列表
     */
    List<UmsMemberRecommendation> selectByMemberId(@Param("memberId") Long memberId);

    /**
     * 批量插入或更新用户推荐记录
     * @param recommendations 用户推荐记录列表
     * @return 插入或更新数量
     */
    int batchInsertOrUpdate(@Param("list") List<UmsMemberRecommendation> recommendations);

    /**
     * 查询推荐类型统计
     * @return 统计结果（推荐类型 -> 数量）
     */
    List<Map<String, Object>> selectGroupByRecommendType();
}