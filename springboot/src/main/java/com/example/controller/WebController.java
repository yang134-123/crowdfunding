package com.example.controller;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.example.common.Result;
import com.example.common.enums.RoleEnum;
import com.example.entity.*;
import com.example.service.*;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
public class WebController {

    @Resource
    private AdminService adminService;
    @Resource
    private UserService userService;
    @Resource
    ProjectService projectService;
    @Resource
    ActivityService activityService;
    @Resource
    DonateService donateService;

    /**
     * 默认请求接口
     */
    @GetMapping("/")
    public Result hello () {
        return Result.success();
    }

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Account account) {
        Account loginAccount = null;
        if (RoleEnum.ADMIN.name().equals(account.getRole())) {
            loginAccount = adminService.login(account);
        }
        if (RoleEnum.USER.name().equals(account.getRole())) {
            loginAccount = userService.login(account);
        }
        return Result.success(loginAccount);
    }

    /**
     * 注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.add(user);
        return Result.success();
    }

    /**
     * 修改密码
     */
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account) {
        if (RoleEnum.ADMIN.name().equals(account.getRole())) {
            adminService.updatePassword(account);
        }
        if (RoleEnum.USER.name().equals(account.getRole())) {
            userService.updatePassword(account);
        }
        return Result.success();
    }

    @GetMapping("/selectCount")
    public Result selectCount () {
        List<Project> projectList = projectService.selectAll(null).stream().filter(project -> project.getStatus().equals("通过")).toList();
        List<Activity> activityList = activityService.selectAll(null);
        List<Donate> donateList = donateService.selectAll(null);
        BigDecimal total = donateList.stream().map(Donate::getMoney).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        Map<String, Object> map = new HashMap<>();
        map.put("project", projectList.size());
        map.put("activity", activityList.size());
        map.put("donate", donateList.size());
        map.put("money", total);
        return Result.success(map);
    }

    @GetMapping("/selectLine")
    public Result selectLine() {
        Map<String, Object> map = new HashMap<>();
        Date date = new Date();
        DateTime startDate = DateUtil.offsetDay(date, -6);
        List<DateTime> dateTimeList = DateUtil.rangeToList(startDate, date, DateField.DAY_OF_YEAR);
        List<String> dateStrList = dateTimeList.stream().map(DateUtil::formatDate).toList();  //  [2025-12-21, 2025-12-22]
        List<BigDecimal> totalList = new ArrayList<>();
        for (String day : dateStrList) {
            List<Donate> donateList = donateService.selectAll(null);
            BigDecimal total = donateList.stream().filter(donate -> donate.getTime().contains(day)).map(Donate::getMoney).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
            totalList.add(total);
        }
        map.put("x", dateStrList);
        map.put("y", totalList);
        return Result.success(map);
    }

    @GetMapping("/selectPie")
    public Result selectPie() {
        List<Map<String, Object>> mapList = new ArrayList<>();
        List<Activity> activityList = activityService.selectAll(null);
        List<Donate> donateList = donateService.selectAll(null);
        for (Activity activity : activityList) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("name", activity.getName());
            // 筛选出当前活动的所有的捐款的总金额
            BigDecimal total = donateList.stream().filter(donate -> donate.getType().equals("公益活动") && donate.getFid().equals(activity.getId()))
                    .map(Donate::getMoney).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
            map.put("value", total);
            if (total.compareTo(BigDecimal.ZERO) > 0) {
                mapList.add(map);
            }
        }
        return Result.success(mapList);
    }


}
