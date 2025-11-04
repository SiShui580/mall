package com.macro.mall.useroperation.model;

import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户行为记录表
 * Created by macro on 2024/5/20.
 */
public class UmsMemberBehavior implements Serializable {
    private Long id;

    @ApiModelProperty(value = "用户ID")
    private Long memberId;

    @ApiModelProperty(value = "行为类型：1->浏览商品；2->添加购物车；3->购买商品；4->收藏商品；5->分享商品；6->评论商品；7->登录；8->注册；9->登出；10->查看订单；11->取消订单；12->完成订单")
    private Integer behaviorType;

    @ApiModelProperty(value = "关联ID（如商品ID、订单ID等）")
    private Long relatedId;

    @ApiModelProperty(value = "行为详情")
    private String behaviorDetail;

    @ApiModelProperty(value = "行为发生时间")
    private Date createTime;

    @ApiModelProperty(value = "IP地址")
    private String ip;

    @ApiModelProperty(value = "设备信息")
    private String deviceInfo;

    @ApiModelProperty(value = "浏览器信息")
    private String browserInfo;

    @ApiModelProperty(value = "地理位置")
    private String location;

    private static final long serialVersionUID = 1L;

    // getter和setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public Integer getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(Integer behaviorType) {
        this.behaviorType = behaviorType;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }

    public String getBehaviorDetail() {
        return behaviorDetail;
    }

    public void setBehaviorDetail(String behaviorDetail) {
        this.behaviorDetail = behaviorDetail;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public String getBrowserInfo() {
        return browserInfo;
    }

    public void setBrowserInfo(String browserInfo) {
        this.browserInfo = browserInfo;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}