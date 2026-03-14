package com.example.controller;

import com.example.common.Result;
import com.example.entity.Story;
import com.example.service.StoryService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/story")
public class StoryController {

    @Resource
    private StoryService storyService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Story story) {
        storyService.add(story);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Story story) {
        storyService.updateById(story);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        storyService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        storyService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Story story = storyService.selectById(id);
        return Result.success(story);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Story story) {
        List<Story> list = storyService.selectAll(story);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Story story,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Story> pageInfo = storyService.selectPage(story, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
