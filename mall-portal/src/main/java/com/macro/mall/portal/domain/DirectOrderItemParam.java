package com.macro.mall.portal.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 直接生成订单时的商品信息参数
 * Created by macro on 2018/8/30.
 */
@Data
@EqualsAndHashCode
public class DirectOrderItemParam {
    @ApiModelProperty("商品ID")
    private Long productId;
    @ApiModelProperty("商品SKU ID")
    private Long productSkuId;
    @ApiModelProperty("购买数量")
    private Integer quantity;
}