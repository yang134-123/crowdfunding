package com.example.controller;

import com.example.common.Result;
import com.example.entity.Donate;
import com.example.service.DonateService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/donate")
public class DonateController {

    @Resource
    private DonateService donateService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Donate donate) {
        donateService.add(donate);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Donate donate) {
        donateService.updateById(donate);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        donateService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        donateService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Donate donate = donateService.selectById(id);
        return Result.success(donate);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Donate donate) {
        List<Donate> list = donateService.selectAll(donate);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Donate donate,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Donate> pageInfo = donateService.selectPage(donate, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
