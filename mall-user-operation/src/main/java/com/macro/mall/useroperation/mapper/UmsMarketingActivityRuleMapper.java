package com.macro.mall.useroperation.mapper;

import com.macro.mall.useroperation.model.UmsMarketingActivityRule;
import com.macro.mall.useroperation.model.UmsMarketingActivityRuleExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface UmsMarketingActivityRuleMapper {
    long countByExample(UmsMarketingActivityRuleExample example);

    int deleteByExample(UmsMarketingActivityRuleExample example);

    int deleteByPrimaryKey(Long id);

    int insert(UmsMarketingActivityRule record);

    int insertSelective(UmsMarketingActivityRule record);

    List<UmsMarketingActivityRule> selectByExample(UmsMarketingActivityRuleExample example);

    UmsMarketingActivityRule selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") UmsMarketingActivityRule record, @Param("example") UmsMarketingActivityRuleExample example);

    int updateByExample(@Param("record") UmsMarketingActivityRule record, @Param("example") UmsMarketingActivityRuleExample example);

    int updateByPrimaryKeySelective(UmsMarketingActivityRule record);

    int updateByPrimaryKey(UmsMarketingActivityRule record);

    // 自定义方法
    List<UmsMarketingActivityRule> selectByActivityId(@Param("activityId") Long activityId);

    List<UmsMarketingActivityRule> selectByActivityIdAndType(@Param("activityId") Long activityId, @Param("type") Integer type);

    int batchInsert(@Param("list") List<UmsMarketingActivityRule> list);
}