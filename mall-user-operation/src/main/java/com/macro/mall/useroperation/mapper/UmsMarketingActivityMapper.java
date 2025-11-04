package com.macro.mall.useroperation.mapper;

import com.macro.mall.useroperation.model.UmsMarketingActivity;
import com.macro.mall.useroperation.model.UmsMarketingActivityExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface UmsMarketingActivityMapper {
    long countByExample(UmsMarketingActivityExample example);

    int deleteByExample(UmsMarketingActivityExample example);

    int deleteByPrimaryKey(Long id);

    int insert(UmsMarketingActivity record);

    int insertSelective(UmsMarketingActivity record);

    List<UmsMarketingActivity> selectByExample(UmsMarketingActivityExample example);

    UmsMarketingActivity selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") UmsMarketingActivity record, @Param("example") UmsMarketingActivityExample example);

    int updateByExample(@Param("record") UmsMarketingActivity record, @Param("example") UmsMarketingActivityExample example);

    int updateByPrimaryKeySelective(UmsMarketingActivity record);

    int updateByPrimaryKey(UmsMarketingActivity record);

    // 自定义方法
    List<UmsMarketingActivity> selectByStatus(@Param("status") Integer status);

    List<UmsMarketingActivity> selectByTimeRange(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<UmsMarketingActivity> selectByType(@Param("type") Integer type);

    List<UmsMarketingActivity> selectOrderByCoverageCountDesc();

    List<UmsMarketingActivity> selectOrderByConversionRateDesc();
}