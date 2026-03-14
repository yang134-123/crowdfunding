package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Activity;
import com.example.entity.Project;
import com.example.entity.WithDraw;
import com.example.exception.CustomException;
import com.example.mapper.WithDrawMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 业务层方法
 */
@Service
public class WithDrawService {

    @Resource
    private WithDrawMapper withDrawMapper;
    @Resource
    ProjectService projectService;

    public void add(WithDraw withDraw) {
        // 消耗项目的余额
        Project project = projectService.selectById(withDraw.getProjectId());
        BigDecimal account = project.getAccount();
        if (withDraw.getMoney().compareTo(account) > 0) {
            throw new CustomException("500", "对不起，项目当前余额不足");
        }
        project.setAccount(project.getAccount().subtract(withDraw.getMoney()));
        projectService.updateProjectById(project);
        withDraw.setTime(DateUtil.now());
        withDrawMapper.insert(withDraw);
    }

    public void updateById(WithDraw withDraw) {
        withDrawMapper.updateById(withDraw);
    }

    public void deleteById(Integer id) {
        withDrawMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            withDrawMapper.deleteById(id);
        }
    }

    public WithDraw selectById(Integer id) {
        return withDrawMapper.selectById(id);
    }

    public List<WithDraw> selectAll(WithDraw withDraw) {
        return withDrawMapper.selectAll(withDraw);
    }

    public PageInfo<WithDraw> selectPage(WithDraw withDraw, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<WithDraw> list = withDrawMapper.selectAll(withDraw);
        return PageInfo.of(list);
    }

}
