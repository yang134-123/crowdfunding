package com.example.mapper;

import com.example.entity.ActivityCost;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ActivityCostMapper {

    int insert(ActivityCost activityCost);

    void updateById(ActivityCost activityCost);

    void deleteById(Integer id);

    @Select("select * from `activityCost` where id = #{id}")
    ActivityCost selectById(Integer id);

    List<ActivityCost> selectAll(ActivityCost activityCost);

}
