package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Story;
import com.example.mapper.StoryMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class StoryService {

    @Resource
    private StoryMapper storyMapper;

    public void add(Story story) {
        story.setTime(DateUtil.now());
        story.setStatus("待审核");
        story.setReadCount(0);
        storyMapper.insert(story);
    }

    public void updateById(Story story) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            story.setStatus("待审核");
            story.setReason("");
        }
        storyMapper.updateById(story);
    }

    public void deleteById(Integer id) {
        storyMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            storyMapper.deleteById(id);
        }
    }

    public Story selectById(Integer id) {
        storyMapper.updateReadCount(id);
        return storyMapper.selectById(id);
    }

    public List<Story> selectAll(Story story) {
        return storyMapper.selectAll(story);
    }

    public PageInfo<Story> selectPage(Story story, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Story> list = storyMapper.selectAll(story);
        return PageInfo.of(list);
    }

}
