package com.macro.mall.useroperation.service.impl;

import com.macro.mall.useroperation.mapper.UmsMarketingActivityMapper;
import com.macro.mall.useroperation.mapper.UmsMarketingActivityRuleMapper;
import com.macro.mall.useroperation.model.UmsMarketingActivity;
import com.macro.mall.useroperation.model.UmsMarketingActivityExample;
import com.macro.mall.useroperation.model.UmsMarketingActivityRule;
import com.macro.mall.useroperation.model.UmsMarketingActivityRuleExample;
import com.macro.mall.useroperation.service.UmsMarketingActivityService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * 营销活动Service实现类
 * Created by macro on 2024/5/20.
 */
@Service
public class UmsMarketingActivityServiceImpl implements UmsMarketingActivityService {
    @Autowired
    private UmsMarketingActivityMapper activityMapper;
    @Autowired
    private UmsMarketingActivityRuleMapper ruleMapper;

    @Override
    public int create(UmsMarketingActivity activity) {
        activity.setStatus(0); // 默认未开始
        activity.setCreateTime(new Date());
        activity.setUpdateTime(new Date());
        return activityMapper.insertSelective(activity);
    }

    @Override
    public UmsMarketingActivity getById(Long id) {
        return activityMapper.selectByPrimaryKey(id);
    }

    @Override
    public int update(Long id, UmsMarketingActivity activity) {
        activity.setId(id);
        activity.setUpdateTime(new Date());
        return activityMapper.updateByPrimaryKeySelective(activity);
    }

    @Override
    public int delete(Long id) {
        // 删除活动
        int result = activityMapper.deleteByPrimaryKey(id);
        if (result > 0) {
            // 删除关联的规则
            UmsMarketingActivityRuleExample example = new UmsMarketingActivityRuleExample();
            example.createCriteria().andActivityIdEqualTo(id);
            ruleMapper.deleteByExample(example);
        }
        return result;
    }

    @Override
    public int batchDelete(List<Long> ids) {
        UmsMarketingActivityExample example = new UmsMarketingActivityExample();
        example.createCriteria().andIdIn(ids);
        int result = activityMapper.deleteByExample(example);
        if (result > 0) {
            // 删除关联的规则
            UmsMarketingActivityRuleExample ruleExample = new UmsMarketingActivityRuleExample();
            ruleExample.createCriteria().andActivityIdIn(ids);
            ruleMapper.deleteByExample(ruleExample);
        }
        return result;
    }

    @Override
    public PageInfo<UmsMarketingActivity> list(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<UmsMarketingActivity> activities = activityMapper.selectByExample(new UmsMarketingActivityExample());
        return new PageInfo<>(activities);
    }

    @Override
    public List<UmsMarketingActivity> listByStatus(Integer status) {
        return activityMapper.selectByStatus(status);
    }

    @Override
    public List<UmsMarketingActivity> listByTimeRange(String startTime, String endTime) {
        return activityMapper.selectByTimeRange(startTime, endTime);
    }

    @Override
    public List<UmsMarketingActivity> listByType(Integer type) {
        return activityMapper.selectByType(type);
    }

    @Override
    public int enable(Long id) {
        UmsMarketingActivity activity = new UmsMarketingActivity();
        activity.setId(id);
        activity.setStatus(1); // 进行中
        activity.setUpdateTime(new Date());
        return activityMapper.updateByPrimaryKeySelective(activity);
    }

    @Override
    public int disable(Long id) {
        UmsMarketingActivity activity = new UmsMarketingActivity();
        activity.setId(id);
        activity.setStatus(2); // 已结束
        activity.setUpdateTime(new Date());
        return activityMapper.updateByPrimaryKeySelective(activity);
    }

    @Override
    public int cancel(Long id) {
        UmsMarketingActivity activity = new UmsMarketingActivity();
        activity.setId(id);
        activity.setStatus(3); // 已取消
        activity.setUpdateTime(new Date());
        return activityMapper.updateByPrimaryKeySelective(activity);
    }

    @Override
    public boolean execute(Long id, Long memberId) {
        UmsMarketingActivity activity = getById(id);
        if (activity == null) {
            return false;
        }
        // 检查活动状态
        if (activity.getStatus() != 1) {
            return false;
        }
        // 检查活动时间
        Date now = new Date();
        if (now.before(activity.getStartTime()) || now.after(activity.getEndTime())) {
            return false;
        }
        // 执行活动规则
        return executeRule(activity, memberId);
    }

    @Override
    public boolean executeRule(UmsMarketingActivity activity, Long memberId) {
        // 获取活动规则
        List<UmsMarketingActivityRule> rules = getRules(activity.getId());
        if (CollectionUtils.isEmpty(rules)) {
            return false;
        }

        // 分离不同类型的规则
        List<UmsMarketingActivityRule> audienceRules = new ArrayList<>();
        List<UmsMarketingActivityRule> triggerRules = new ArrayList<>();
        List<UmsMarketingActivityRule> rewardRules = new ArrayList<>();

        for (UmsMarketingActivityRule rule : rules) {
            switch (rule.getType()) {
                case 1: // 受众规则
                    audienceRules.add(rule);
                    break;
                case 2: // 触发规则
                    triggerRules.add(rule);
                    break;
                case 3: // 奖励规则
                    rewardRules.add(rule);
                    break;
                default:
                    break;
            }
        }

        // 检查受众规则
        if (!checkAudienceRules(audienceRules, memberId)) {
            return false;
        }

        // 检查触发规则
        if (!checkTriggerRules(triggerRules, memberId)) {
            return false;
        }

        // 执行奖励规则
        if (!executeRewardRules(rewardRules, memberId)) {
            return false;
        }

        // 更新活动参与人数
        updateParticipateCount(activity.getId());

        return true;
    }

    @Override
    public Map<String, Object> getEffectStatistics(Long id) {
        UmsMarketingActivity activity = getById(id);
        if (activity == null) {
            return Collections.emptyMap();
        }

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("activityId", activity.getId());
        statistics.put("activityName", activity.getName());
        statistics.put("coverageCount", activity.getCoverageCount());
        statistics.put("participateCount", activity.getParticipateCount());
        statistics.put("conversionRate", activity.getConversionRate());
        statistics.put("salesAmount", activity.getSalesAmount());

        // 计算转化率
        if (activity.getCoverageCount() > 0) {
            double conversionRate = (double) activity.getParticipateCount() / activity.getCoverageCount();
            statistics.put("conversionRate", conversionRate);
        } else {
            statistics.put("conversionRate", 0.0);
        }

        return statistics;
    }

    @Override
    public List<Map<String, Object>> getEffectTrend(Long id, Integer days) {
        // TODO: 实现活动效果趋势查询
        return Collections.emptyList();
    }

    @Override
    public List<UmsMarketingActivityRule> getRules(Long activityId) {
        return ruleMapper.selectByActivityId(activityId);
    }

    @Override
    public List<UmsMarketingActivityRule> getRulesByType(Long activityId, Integer type) {
        return ruleMapper.selectByActivityIdAndType(activityId, type);
    }

    @Override
    public int addRule(UmsMarketingActivityRule rule) {
        rule.setCreateTime(new Date());
        rule.setUpdateTime(new Date());
        return ruleMapper.insertSelective(rule);
    }

    @Override
    public int batchAddRules(List<UmsMarketingActivityRule> rules) {
        for (UmsMarketingActivityRule rule : rules) {
            rule.setCreateTime(new Date());
            rule.setUpdateTime(new Date());
        }
        return ruleMapper.batchInsert(rules);
    }

    @Override
    public int deleteRule(Long id) {
        return ruleMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int batchDeleteRules(List<Long> ids) {
        UmsMarketingActivityRuleExample example = new UmsMarketingActivityRuleExample();
        example.createCriteria().andIdIn(ids);
        return ruleMapper.deleteByExample(example);
    }

    @Override
    public int updateRule(Long id, UmsMarketingActivityRule rule) {
        rule.setId(id);
        rule.setUpdateTime(new Date());
        return ruleMapper.updateByPrimaryKeySelective(rule);
    }

    /**
     * 检查受众规则
     */
    private boolean checkAudienceRules(List<UmsMarketingActivityRule> rules, Long memberId) {
        if (CollectionUtils.isEmpty(rules)) {
            return true; // 没有受众规则，默认通过
        }

        // TODO: 实现受众规则检查逻辑
        return true;
    }

    /**
     * 检查触发规则
     */
    private boolean checkTriggerRules(List<UmsMarketingActivityRule> rules, Long memberId) {
        if (CollectionUtils.isEmpty(rules)) {
            return true; // 没有触发规则，默认通过
        }

        // TODO: 实现触发规则检查逻辑
        return true;
    }

    /**
     * 执行奖励规则
     */
    private boolean executeRewardRules(List<UmsMarketingActivityRule> rules, Long memberId) {
        if (CollectionUtils.isEmpty(rules)) {
            return true; // 没有奖励规则，默认通过
        }

        // TODO: 实现奖励规则执行逻辑
        return true;
    }

    /**
     * 更新活动参与人数
     */
    private void updateParticipateCount(Long activityId) {
        UmsMarketingActivity activity = getById(activityId);
        if (activity != null) {
            activity.setParticipateCount(activity.getParticipateCount() + 1);
            activity.setUpdateTime(new Date());
            activityMapper.updateByPrimaryKeySelective(activity);
        }
    }
}