package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Activity;
import com.example.entity.Donate;
import com.example.entity.Project;
import com.example.mapper.DonateMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class DonateService {

    @Resource
    private DonateMapper donateMapper;
    @Resource
    ActivityService activityService;
    @Resource
    ProjectService projectService;

    @Transactional
    public void add(Donate donate) {
        if (donate.getType().equals("众筹项目")) {
            Project project = projectService.selectById(donate.getFid());
            project.setCount(project.getCount() + 1);
            // 更新当前的金额
            project.setCurrent(project.getCurrent().add(donate.getMoney()));
            projectService.updateById(project);
        }
        if (donate.getType().equals("公益活动")) {
            Activity activity = activityService.selectById(donate.getFid());
            activity.setCount(activity.getCount() + 1);
            // 更新当前的金额
            activity.setCurrent(activity.getCurrent().add(donate.getMoney()));
            activityService.updateById(activity);
        }
        donate.setTime(DateUtil.now());
        donateMapper.insert(donate);
    }

    public void updateById(Donate donate) {
        donateMapper.updateById(donate);
    }

    public void deleteById(Integer id) {
        donateMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            donateMapper.deleteById(id);
        }
    }

    public Donate selectById(Integer id) {
        return donateMapper.selectById(id);
    }

    public List<Donate> selectAll(Donate donate) {
        return donateMapper.selectAll(donate);
    }

    public PageInfo<Donate> selectPage(Donate donate, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Donate> list = donateMapper.selectAll(donate);
        for (Donate d : list) {
            if (d.getType().equals("众筹项目")) {
                Project project = projectService.selectById(d.getFid());
                d.setName(project.getName());
            }
            if (d.getType().equals("公益活动")) {
                Activity activity = activityService.selectById(d.getFid());
                d.setName(activity.getName());
            }
        }
        return PageInfo.of(list);
    }

}
