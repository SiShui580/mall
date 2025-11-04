package com.macro.mall.useroperation.service.impl;

import com.macro.mall.useroperation.mapper.UmsMemberBehaviorMapper;
import com.macro.mall.useroperation.model.UmsMemberBehavior;
import com.macro.mall.useroperation.service.UmsMemberBehaviorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户行为记录Service实现类
 * Created by macro on 2024/5/20.
 */
@Service
public class UmsMemberBehaviorServiceImpl implements UmsMemberBehaviorService {

    @Autowired
    private UmsMemberBehaviorMapper behaviorMapper;

    @Override
    public boolean recordBehavior(UmsMemberBehavior behavior) {
        behavior.setCreateTime(new Date());
        return behaviorMapper.insert(behavior) > 0;
    }

    @Override
    public List<UmsMemberBehavior> listByMemberId(Long memberId, Pageable pageable) {
        int pageNum = pageable.getPageNumber() * pageable.getPageSize();
        int pageSize = pageable.getPageSize();
        return behaviorMapper.selectByMemberId(memberId, pageSize, pageNum);
    }

    @Override
    public List<UmsMemberBehavior> listByBehaviorType(Integer behaviorType, Date startTime, Date endTime, Pageable pageable) {
        int pageNum = pageable.getPageNumber() * pageable.getPageSize();
        int pageSize = pageable.getPageSize();
        return behaviorMapper.selectByBehaviorType(behaviorType, startTime, endTime, pageSize, pageNum);
    }

    @Override
    public List<UmsMemberBehavior> listByTimeRange(Date startTime, Date endTime, Pageable pageable) {
        int pageNum = pageable.getPageNumber() * pageable.getPageSize();
        int pageSize = pageable.getPageSize();
        return behaviorMapper.selectByTimeRange(startTime, endTime, pageSize, pageNum);
    }

    @Override
    public List<Map<String, Object>> groupByBehaviorType(Date startTime, Date endTime) {
        return behaviorMapper.selectGroupByBehaviorType(startTime, endTime);
    }

    @Override
    public List<Map<String, Object>> groupByHour(Date date) {
        return behaviorMapper.selectGroupByHour(date);
    }

    @Override
    public List<UmsMemberBehavior> getRecentBehavior(Long memberId, Integer limit) {
        return behaviorMapper.selectRecentBehavior(memberId, limit);
    }

    @Override
    public Integer countBehavior(Long memberId, Integer behaviorType, Date startTime, Date endTime) {
        return behaviorMapper.countBehavior(memberId, behaviorType, startTime, endTime);
    }
}