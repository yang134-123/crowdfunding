package com.example.mapper;

import com.example.entity.Story;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface StoryMapper {

    int insert(Story story);

    void updateById(Story story);

    void deleteById(Integer id);

    Story selectById(Integer id);

    List<Story> selectAll(Story story);

    @Update("update story set read_count = read_count + 1 where id = #{id}")
    void updateReadCount(Integer id);

}
