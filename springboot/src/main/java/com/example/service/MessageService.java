package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Message;
import com.example.mapper.MessageMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class MessageService {

    @Resource
    private MessageMapper messageMapper;

    public void add(Message message) {
        message.setTime(DateUtil.now());
        messageMapper.insert(message);
    }

    public void updateById(Message message) {
        if (message.getReply() != null) {
            message.setReplyTime(DateUtil.now());
        }
        messageMapper.updateById(message);
    }

    public void deleteById(Integer id) {
        messageMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            messageMapper.deleteById(id);
        }
    }

    public Message selectById(Integer id) {
        return messageMapper.selectById(id);
    }

    public List<Message> selectAll(Message message) {
        return messageMapper.selectAll(message);
    }

    public PageInfo<Message> selectPage(Message message, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Message> list = messageMapper.selectAll(message);
        return PageInfo.of(list);
    }

}
