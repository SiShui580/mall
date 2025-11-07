package com.macro.mall.portal.service;

import com.macro.mall.model.OmsCartItem;
import com.macro.mall.portal.domain.CartPromotionItem;
import com.macro.mall.portal.domain.DirectOrderItemParam;

import java.util.List;

/**
 * 促销管理Service
 * Created by macro on 2018/8/27.
 */
public interface OmsPromotionService {
    /**
     * 计算购物车中的促销活动信息
     * @param cartItemList 购物车
     */
    List<CartPromotionItem> calcCartPromotion(List<OmsCartItem> cartItemList);
    
    /**
     * 计算直接购买商品的促销活动信息
     * @param items 直接购买的商品信息
     */
    List<CartPromotionItem> calcDirectOrderPromotion(List<DirectOrderItemParam> items);
}
