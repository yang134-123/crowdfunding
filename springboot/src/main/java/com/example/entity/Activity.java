package com.example.entity;

import java.math.BigDecimal;

public class Activity {

    /**主键ID */
    private Integer id;
    /**名称 */
    private String name;
    /**图片 */
    private String img;
    /**简介 */
    private String descr;
    /**详情 */
    private String content;
    /**总金额 */
    private BigDecimal total;
    /**当前金额 */
    private BigDecimal current;
    /**余额 */
    private BigDecimal account;
    /**开始日期 */
    private String start;
    /**结束日期 */
    private String end;
    /**浏览量 */
    private Integer readCount;
    /**募集编号 */
    private String no;
    /**募集单位 */
    private String groups;
    /**联系电话 */
    private String phone;
    /**单位地址 */
    private String address;
    /**发布时间 */
    private String time;
    /**募捐状态 */
    private String donateStatus;
    /**捐赠次数 */
    private Integer count;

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

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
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

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public Integer getReadCount() {
        return readCount;
    }

    public void setReadCount(Integer readCount) {
        this.readCount = readCount;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public String getGroups() {
        return groups;
    }

    public void setGroups(String groups) {
        this.groups = groups;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDonateStatus() {
        return donateStatus;
    }

    public void setDonateStatus(String donateStatus) {
        this.donateStatus = donateStatus;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
