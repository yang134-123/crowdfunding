package com.example.entity;

import java.math.BigDecimal;

public class Project {

    /**主键ID */
    private Integer id;
    /**项目名称 */
    private String name;
    /**图片 */
    private String img;
    /**项目故事 */
    private String content;
    /**筹款总额 */
    private BigDecimal total;
    /**已筹金额 */
    private BigDecimal current;
    /**余额 */
    private BigDecimal account;
    /**捐款次数 */
    private Integer count;
    /**性别 */
    private String sex;
    /**年龄 */
    private String age;
    /**所在位置 */
    private String location;
    /**事由 */
    private String descr;
    /**浏览次数 */
    private Integer readCount;
    /**发起人 */
    private Integer userId;
    private String userName;
    /**发布时间 */
    private String time;
    /**审核状态 */
    private String status;
    /**审核理由 */
    private String reason;
    /**捐赠状态 */
    private String donateStatus;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getCurrent() {
        return current;
    }

    public void setCurrent(BigDecimal current) {
        this.current = current;
    }

    public BigDecimal getAccount() {
        return account;
    }

    public void setAccount(BigDecimal account) {
        this.account = account;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public Integer getReadCount() {
        return readCount;
    }

    public void setReadCount(Integer readCount) {
        this.readCount = readCount;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDonateStatus() {
        return donateStatus;
    }

    public void setDonateStatus(String donateStatus) {
        this.donateStatus = donateStatus;
    }
}
