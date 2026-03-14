package com.example.mapper;

import com.example.entity.Donate;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface DonateMapper {

    int insert(Donate donate);

    void updateById(Donate donate);

    void deleteById(Integer id);

    @Select("select * from `donate` where id = #{id}")
    Donate selectById(Integer id);

    List<Donate> selectAll(Donate donate);

}
