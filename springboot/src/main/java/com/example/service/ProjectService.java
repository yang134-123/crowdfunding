package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Project;
import com.example.mapper.ProjectMapper;
import com.example.utils.TokenUtils;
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
public class ProjectService {

    @Resource
    private ProjectMapper projectMapper;

    public void add(Project project) {
        project.setTime(DateUtil.now());
        project.setCount(0);
        project.setReadCount(0);
        project.setCurrent(BigDecimal.ZERO);
        project.setAccount(BigDecimal.ZERO);
        project.setStatus("待审核");
        projectMapper.insert(project);
    }

    public void updateById(Project project) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            project.setStatus("待审核");
            project.setReason("");
        }
        projectMapper.updateById(project);
    }

    public void updateProjectById(Project project) {
        projectMapper.updateById(project);
    }

    public void deleteById(Integer id) {
        projectMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            projectMapper.deleteById(id);
        }
    }

    public Project selectById(Integer id) {
        projectMapper.updateReadCount(id);
        return projectMapper.selectById(id);
    }

    public List<Project> selectAll(Project project) {
        return projectMapper.selectAll(project);
    }

    public PageInfo<Project> selectPage(Project project, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Project> list = projectMapper.selectAll(project);
        return PageInfo.of(list);
    }

    public Project updateReadCount(Integer id) {
        projectMapper.updateReadCount(id);
        return projectMapper.selectById(id);
    }

}
