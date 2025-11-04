package com.macro.mall.useroperation.model;

import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

/**
 * 数据洞察表
 * Created by macro on 2024/5/20.
 */
public class UmsDataInsight implements Serializable {
    private Long id;

    @ApiModelProperty(value = "洞察类型：1->用户行为；2->用户画像；3->销售数据；4->产品数据；5->营销活动；6->其他")
    private Integer type;

    @ApiModelProperty(value = "洞察名称")
    private String name;

    @ApiModelProperty(value = "洞察描述")
    private String description;

    @ApiModelProperty(value = "洞察结果（JSON格式）")
    private String result;

    @ApiModelProperty(value = "洞察状态：0->待处理；1->处理中；2->已完成；3->失败")
    private Integer status;

    @ApiModelProperty(value = "洞察生成时间")
    private Date createTime;

    @ApiModelProperty(value = "洞察更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "生成洞察的用户ID")
    private Long userId;

    private static final long serialVersionUID = 1L;

    // getter和setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}