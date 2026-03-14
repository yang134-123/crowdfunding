package com.example.mapper;

import com.example.entity.WithDraw;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface WithDrawMapper {

    int insert(WithDraw withDraw);

    void updateById(WithDraw withDraw);

    void deleteById(Integer id);

    @Select("select * from `with_draw` where id = #{id}")
    WithDraw selectById(Integer id);

    List<WithDraw> selectAll(WithDraw withDraw);

}
