package com.example.controller;

import com.example.common.Result;
import com.example.entity.ActivityCost;
import com.example.service.ActivityCostService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/activityCost")
public class ActivityCostController {

    @Resource
    private ActivityCostService activityCostService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody ActivityCost activityCost) {
        activityCostService.add(activityCost);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody ActivityCost activityCost) {
        activityCostService.updateById(activityCost);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        activityCostService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        activityCostService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        ActivityCost activityCost = activityCostService.selectById(id);
        return Result.success(activityCost);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(ActivityCost activityCost) {
        List<ActivityCost> list = activityCostService.selectAll(activityCost);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(ActivityCost activityCost,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<ActivityCost> pageInfo = activityCostService.selectPage(activityCost, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
