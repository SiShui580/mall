package com.macro.mall.portal.domain;

import com.macro.mall.model.PmsProduct;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * AI导购响应结果
 * Created by macro on 2023/10/10.
 */
@Getter
@Setter
public class AIShoppingGuideResponse {
    @ApiModelProperty("回答内容")
    private String answer;
    
    @ApiModelProperty("推荐商品列表")
    private List<PmsProduct> recommendedProducts;
    
    @ApiModelProperty("搭配建议")
    private List<String> matchingSuggestions;
    
    @ApiModelProperty("相关商品分类")
    private List<String> relatedCategories;
}