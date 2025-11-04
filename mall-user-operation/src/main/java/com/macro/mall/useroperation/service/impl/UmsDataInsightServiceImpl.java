package com.macro.mall.useroperation.service.impl;

import com.macro.mall.useroperation.mapper.UmsDataInsightMapper;
import com.macro.mall.useroperation.mapper.UmsMemberBehaviorMapper;
import com.macro.mall.useroperation.model.UmsDataInsight;
import com.macro.mall.useroperation.model.UmsDataInsightExample;
import com.macro.mall.useroperation.model.UmsMemberBehavior;
import com.macro.mall.useroperation.model.UmsMemberBehaviorExample;
import com.macro.mall.useroperation.service.UmsDataInsightService;
import com.macro.mall.model.PmsProduct;
import com.macro.mall.model.UmsMember;
import com.macro.mall.mapper.PmsProductMapper;
import com.macro.mall.mapper.UmsMemberMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据洞察Service实现类
 * Created by macro on 2024/5/20.
 */
@Service
public class UmsDataInsightServiceImpl implements UmsDataInsightService {
    @Autowired
    private UmsDataInsightMapper insightMapper;
    @Autowired
    private UmsMemberBehaviorMapper behaviorMapper;
    @Autowired
    private PmsProductMapper productMapper;
    @Autowired
    private UmsMemberMapper memberMapper;
    @Autowired
    private Gson gson;

    @Override
    public int create(UmsDataInsight insight) {
        insight.setStatus(0); // 默认待处理
        insight.setCreateTime(new Date());
        insight.setUpdateTime(new Date());
        return insightMapper.insertSelective(insight);
    }

    @Override
    public UmsDataInsight getById(Long id) {
        return insightMapper.selectByPrimaryKey(id);
    }

    @Override
    public int update(Long id, UmsDataInsight insight) {
        insight.setId(id);
        insight.setUpdateTime(new Date());
        return insightMapper.updateByPrimaryKeySelective(insight);
    }

    @Override
    public int delete(Long id) {
        return insightMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int batchDelete(List<Long> ids) {
        UmsDataInsightExample example = new UmsDataInsightExample();
        example.createCriteria().andIdIn(ids);
        return insightMapper.deleteByExample(example);
    }

    @Override
    public PageInfo<UmsDataInsight> list(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<UmsDataInsight> insights = insightMapper.selectByExample(new UmsDataInsightExample());
        return new PageInfo<>(insights);
    }

    @Override
    public List<UmsDataInsight> listByType(Integer type) {
        return insightMapper.selectByType(type);
    }

    @Override
    public List<UmsDataInsight> listByStatus(Integer status) {
        return insightMapper.selectByStatus(status);
    }

    @Override
    public List<UmsDataInsight> listByUserId(Long userId) {
        return insightMapper.selectByUserId(userId);
    }

    @Override
    public boolean execute(Long id) {
        UmsDataInsight insight = getById(id);
        if (insight == null) {
            return false;
        }

        // 更新状态为处理中
        UmsDataInsight updateInsight = new UmsDataInsight();
        updateInsight.setId(id);
        updateInsight.setStatus(1);
        updateInsight.setUpdateTime(new Date());
        insightMapper.updateByPrimaryKeySelective(updateInsight);

        Map<String, Object> result = new HashMap<>();
        boolean success = false;

        try {
            // 根据洞察类型执行相应的分析
            switch (insight.getType()) {
                case 1: // 用户行为洞察
                    result = generateUserBehaviorInsight(insight.getUserId(), 30);
                    break;
                case 2: // 用户画像洞察
                    result = generateUserProfileInsight(insight.getUserId());
                    break;
                case 3: // 销售数据分析
                    result = generateSalesAnalysis(30);
                    break;
                case 4: // 产品数据分析
                    result = generateProductAnalysis(30);
                    break;
                case 5: // 营销活动分析
                    // 解析活动ID
                    Long activityId = null;
                    if (insight.getDescription() != null) {
                        try {
                            Map<String, Object> descMap = gson.fromJson(insight.getDescription(), Map.class);
                            activityId = Long.valueOf(descMap.get("activityId").toString());
                        } catch (Exception e) {
                            // 解析失败，使用默认值
                        }
                    }
                    result = generateMarketingActivityAnalysis(activityId);
                    break;
                default:
                    // 其他类型洞察
                    break;
            }

            // 更新洞察结果和状态
            updateInsight.setResult(gson.toJson(result));
            updateInsight.setStatus(2); // 已完成
            success = true;
        } catch (Exception e) {
            // 分析失败，更新状态为失败
            updateInsight.setStatus(3); // 失败
            e.printStackTrace();
        } finally {
            updateInsight.setUpdateTime(new Date());
            insightMapper.updateByPrimaryKeySelective(updateInsight);
        }

        return success;
    }

    @Override
    public Map<String, Object> generateUserBehaviorInsight(Long userId, Integer days) {
        Map<String, Object> result = new HashMap<>();

        // 获取用户信息
        UmsMember member = memberMapper.selectByPrimaryKey(userId);
        if (member == null) {
            return result;
        }
        result.put("userInfo", member);

        // 计算时间范围
        Date endTime = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endTime);
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startTime = calendar.getTime();

        // 查询用户行为数据
        UmsMemberBehaviorExample example = new UmsMemberBehaviorExample();
        UmsMemberBehaviorExample.Criteria criteria = example.createCriteria();
        criteria.andMemberIdEqualTo(userId);
        criteria.andCreateTimeBetween(startTime, endTime);
        example.setOrderByClause("create_time asc");
        List<UmsMemberBehavior> behaviors = behaviorMapper.selectByExample(example);

        // 行为统计
        long totalVisits = behaviors.size();
        long uniqueDays = behaviors.stream()
                .map(behavior -> {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(behavior.getCreateTime());
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    return cal.getTime();
                })
                .distinct()
                .count();

        // 计算平均会话时长
        long totalDuration = 0;
        if (!CollectionUtils.isEmpty(behaviors)) {
            Date firstVisit = behaviors.get(0).getCreateTime();
            Date lastVisit = behaviors.get(behaviors.size() - 1).getCreateTime();
            totalDuration = lastVisit.getTime() - firstVisit.getTime();
        }
        long avgSessionDuration = totalVisits > 0 ? totalDuration / totalVisits : 0;

        // 行为类型分布
        Map<Integer, Long> behaviorTypeDistribution = behaviors.stream()
                .collect(Collectors.groupingBy(UmsMemberBehavior::getBehaviorType, Collectors.counting()));

        // 热门商品
        Map<Long, Long> productCountMap = behaviors.stream()
                .filter(behavior -> behavior.getRelatedId() != null && behavior.getBehaviorType() != null)
                .filter(behavior -> behavior.getBehaviorType() == 2 || behavior.getBehaviorType() == 3 || behavior.getBehaviorType() == 4)
                .collect(Collectors.groupingBy(UmsMemberBehavior::getRelatedId, Collectors.counting()));

        List<Map<String, Object>> topProducts = productCountMap.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(5)
                .map(entry -> {
                    Map<String, Object> productMap = new HashMap<>();
                    PmsProduct product = productMapper.selectByPrimaryKey(entry.getKey());
                    if (product != null) {
                        productMap.put("productId", product.getId());
                        productMap.put("productName", product.getName());
                        productMap.put("count", entry.getValue());
                    }
                    return productMap;
                })
                .collect(Collectors.toList());

        // 填充结果
        result.put("totalVisits", totalVisits);
        result.put("uniqueDays", uniqueDays);
        result.put("avgSessionDuration", avgSessionDuration);
        result.put("behaviorTypeDistribution", behaviorTypeDistribution);
        result.put("topProducts", topProducts);

        return result;
    }

    @Override
    public Map<String, Object> generateUserProfileInsight(Long userId) {
        Map<String, Object> result = new HashMap<>();

        // 获取用户基本信息
        UmsMember member = memberMapper.selectByPrimaryKey(userId);
        if (member == null) {
            return result;
        }
        result.put("basicInfo", member);

        // 获取用户行为数据
        UmsMemberBehaviorExample example = new UmsMemberBehaviorExample();
        example.createCriteria().andMemberIdEqualTo(userId);
        example.setOrderByClause("create_time desc");
        List<UmsMemberBehavior> behaviors = behaviorMapper.selectByExample(example);

        // 计算用户偏好
        if (!CollectionUtils.isEmpty(behaviors)) {
            // 偏好商品类别
            Map<Long, Long> categoryCountMap = behaviors.stream()
                    .filter(behavior -> behavior.getRelatedId() != null)
                    .map(behavior -> {
                        PmsProduct product = productMapper.selectByPrimaryKey(behavior.getRelatedId());
                        return product != null ? product.getProductCategoryId() : null;
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(categoryId -> categoryId, Collectors.counting()));

            List<Long> preferredCategories = categoryCountMap.entrySet().stream()
                    .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            // 偏好品牌
            Map<Long, Long> brandCountMap = behaviors.stream()
                    .filter(behavior -> behavior.getRelatedId() != null)
                    .map(behavior -> {
                        PmsProduct product = productMapper.selectByPrimaryKey(behavior.getRelatedId());
                        return product != null ? product.getBrandId() : null;
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(brandId -> brandId, Collectors.counting()));

            List<Long> preferredBrands = brandCountMap.entrySet().stream()
                    .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            result.put("preferredCategories", preferredCategories);
            result.put("preferredBrands", preferredBrands);
        }

        return result;
    }

    @Override
    public Map<String, Object> generateSalesAnalysis(Integer days) {
        Map<String, Object> result = new HashMap<>();

        // 计算时间范围
        Date endTime = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endTime);
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startTime = calendar.getTime();

        // TODO: 实现销售数据分析逻辑

        return result;
    }

    @Override
    public Map<String, Object> generateProductAnalysis(Integer days) {
        Map<String, Object> result = new HashMap<>();

        // 计算时间范围
        Date endTime = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endTime);
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startTime = calendar.getTime();

        // TODO: 实现产品数据分析逻辑

        return result;
    }

    @Override
    public Map<String, Object> generateMarketingActivityAnalysis(Long activityId) {
        Map<String, Object> result = new HashMap<>();

        // TODO: 实现营销活动分析逻辑

        return result;
    }

    @Override
    public List<Map<String, Object>> getUserBehaviorTrend(Long userId, Integer days) {
        List<Map<String, Object>> trend = new ArrayList<>();

        // 计算时间范围
        Date endTime = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endTime);
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startTime = calendar.getTime();

        // 查询用户行为数据
        UmsMemberBehaviorExample example = new UmsMemberBehaviorExample();
        UmsMemberBehaviorExample.Criteria criteria = example.createCriteria();
        criteria.andMemberIdEqualTo(userId);
        criteria.andCreateTimeBetween(startTime, endTime);
        example.setOrderByClause("create_time asc");
        List<UmsMemberBehavior> behaviors = behaviorMapper.selectByExample(example);

        // 按天分组统计
        Map<Date, List<UmsMemberBehavior>> behaviorByDay = behaviors.stream()
                .collect(Collectors.groupingBy(behavior -> {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(behavior.getCreateTime());
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    return cal.getTime();
                }));

        // 生成趋势数据
        calendar.setTime(startTime);
        for (int i = 0; i < days; i++) {
            Date date = calendar.getTime();
            List<UmsMemberBehavior> dayBehaviors = behaviorByDay.getOrDefault(date, Collections.emptyList());

            Map<String, Object> dayData = new HashMap<>();
            dayData.put("date", date);
            dayData.put("totalVisits", dayBehaviors.size());
            dayData.put("pageViews", dayBehaviors.stream().filter(b -> b.getBehaviorType() == 1).count());
            dayData.put("addToCarts", dayBehaviors.stream().filter(b -> b.getBehaviorType() == 2).count());
            dayData.put("purchases", dayBehaviors.stream().filter(b -> b.getBehaviorType() == 3).count());

            trend.add(dayData);

            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        return trend;
    }

    @Override
    public Map<String, Object> getUserBehaviorDistribution(Long userId, Integer days) {
        Map<String, Object> distribution = new HashMap<>();

        // 计算时间范围
        Date endTime = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(endTime);
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startTime = calendar.getTime();

        // 查询用户行为数据
        UmsMemberBehaviorExample example = new UmsMemberBehaviorExample();
        UmsMemberBehaviorExample.Criteria criteria = example.createCriteria();
        criteria.andMemberIdEqualTo(userId);
        criteria.andCreateTimeBetween(startTime, endTime);
        List<UmsMemberBehavior> behaviors = behaviorMapper.selectByExample(example);

        // 行为类型分布
        Map<String, Long> behaviorTypeDistribution = behaviors.stream()
                .collect(Collectors.groupingBy(behavior -> {
                    switch (behavior.getBehaviorType()) {
                        case 1: return "pageView";
                        case 2: return "addToCart";
                        case 3: return "purchase";
                        case 4: return "review";
                        case 5: return "share";
                        case 6: return "favorite";
                        case 7: return "click";
                        case 8: return "search";
                        case 9: return "login";
                        case 10: return "logout";
                        case 11: return "register";
                        case 12: return "other";
                        default: return "unknown";
                    }
                }, Collectors.counting()));

        // 时段分布
        Map<String, Long> hourDistribution = behaviors.stream()
                .collect(Collectors.groupingBy(behavior -> {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(behavior.getCreateTime());
                    int hour = cal.get(Calendar.HOUR_OF_DAY);
                    if (hour >= 0 && hour < 6) return "0-6";
                    if (hour >= 6 && hour < 12) return "6-12";
                    if (hour >= 12 && hour < 18) return "12-18";
                    if (hour >= 18 && hour < 24) return "18-24";
                    return "unknown";
                }, Collectors.counting()));

        distribution.put("behaviorType", behaviorTypeDistribution);
        distribution.put("hour", hourDistribution);

        return distribution;
    }

    @Override
    public Map<String, Object> getUserLifecycleAnalysis(Integer days) {
        Map<String, Object> result = new HashMap<>();

        // TODO: 实现用户生命周期分析逻辑

        return result;
    }

    @Override
    public List<Map<String, Object>> getUserSegmentationAnalysis(Integer days) {
        List<Map<String, Object>> segments = new ArrayList<>();

        // TODO: 实现用户分群分析逻辑

        return segments;
    }
}