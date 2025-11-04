package com.macro.mall.useroperation.mapper;

import com.macro.mall.useroperation.model.UmsDataInsight;
import com.macro.mall.useroperation.model.UmsDataInsightExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface UmsDataInsightMapper {
    long countByExample(UmsDataInsightExample example);

    int deleteByExample(UmsDataInsightExample example);

    int deleteByPrimaryKey(Long id);

    int insert(UmsDataInsight record);

    int insertSelective(UmsDataInsight record);

    List<UmsDataInsight> selectByExample(UmsDataInsightExample example);

    UmsDataInsight selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") UmsDataInsight record, @Param("example") UmsDataInsightExample example);

    int updateByExample(@Param("record") UmsDataInsight record, @Param("example") UmsDataInsightExample example);

    int updateByPrimaryKeySelective(UmsDataInsight record);

    int updateByPrimaryKey(UmsDataInsight record);

    // 自定义方法
    List<UmsDataInsight> selectByType(@Param("type") Integer type);

    List<UmsDataInsight> selectByStatus(@Param("status") Integer status);

    List<UmsDataInsight> selectByUserId(@Param("userId") Long userId);

    List<UmsDataInsight> selectOrderByCreateTimeDesc();
}