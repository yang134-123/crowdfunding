package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.common.Constants;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Activity;
import com.example.entity.ActivityCost;
import com.example.exception.CustomException;
import com.example.mapper.ActivityCostMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * 业务层方法
 */
@Service
public class ActivityCostService {

    @Resource
    private ActivityCostMapper activityCostMapper;
    @Resource
    ActivityService activityService;

    @Transactional
    public void add(ActivityCost activityCost) {
        // 消耗活动的余额
        Activity activity = activityService.selectById(activityCost.getActivityId());
        BigDecimal account = activity.getAccount();
        if (activityCost.getMoney().compareTo(account) > 0) {
            throw new CustomException("500", "对不起，活动当前余额不足");
        }
        activity.setAccount(activity.getAccount().subtract(activityCost.getMoney()));
        activityService.updateById(activity);
        activityCost.setTime(DateUtil.now());
        activityCostMapper.insert(activityCost);
    }

    public void updateById(ActivityCost activityCost) {
        activityCostMapper.updateById(activityCost);
    }

    public void deleteById(Integer id) {
        activityCostMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            activityCostMapper.deleteById(id);
        }
    }

    public ActivityCost selectById(Integer id) {
        return activityCostMapper.selectById(id);
    }

    public List<ActivityCost> selectAll(ActivityCost activityCost) {
        return activityCostMapper.selectAll(activityCost);
    }

    public PageInfo<ActivityCost> selectPage(ActivityCost activityCost, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<ActivityCost> list = activityCostMapper.selectAll(activityCost);
        return PageInfo.of(list);
    }


}
