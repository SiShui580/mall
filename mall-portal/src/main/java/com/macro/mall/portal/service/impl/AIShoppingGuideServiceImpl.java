package com.macro.mall.portal.service.impl;

import com.github.pagehelper.PageHelper;
import com.macro.mall.common.api.CommonPage;
import com.macro.mall.mapper.PmsProductMapper;
import com.macro.mall.mapper.PmsProductCategoryMapper;
import com.macro.mall.model.PmsProduct;
import com.macro.mall.model.PmsProductCategory;
import com.macro.mall.model.PmsProductExample;
import com.macro.mall.portal.domain.AIShoppingGuideResponse;
import com.macro.mall.portal.domain.MemberReadHistory;
import com.macro.mall.portal.domain.OmsOrderDetail;
import com.macro.mall.portal.service.AIShoppingGuideService;
import com.macro.mall.portal.service.MemberReadHistoryService;
import com.macro.mall.portal.service.OmsPortalOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AI导购服务实现类
 * Created by macro on 2023/10/10.
 */
@Service
public class AIShoppingGuideServiceImpl implements AIShoppingGuideService {
    @Autowired
    private MemberReadHistoryService memberReadHistoryService;
    @Autowired
    private OmsPortalOrderService portalOrderService;
    @Autowired
    private PmsProductMapper productMapper;
    @Autowired
    private PmsProductCategoryMapper productCategoryMapper;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("MM月dd日");
    private static final Comparator<Map.Entry<Long, Long>> valueComparator = Map.Entry.comparingByValue(Comparator.reverseOrder());

    @Override
    public List<PmsProduct> getPersonalizedRecommendations(Long memberId, Integer pageNum, Integer pageSize) {
        // 获取用户浏览历史
        List<MemberReadHistory> readHistoryList = memberReadHistoryService.list(1, 100).getContent();
        
        // 获取用户购买历史
        CommonPage<OmsOrderDetail> orderPage = portalOrderService.list(null, 1, 100);
        List<OmsOrderDetail> orderDetailList = orderPage.getList();
        
        // 分析用户兴趣爱好，获取感兴趣的商品分类
        List<Long> interestedCategoryIds = analyzeUserInterests(readHistoryList, orderDetailList);
        
        // 根据感兴趣的分类推荐商品
        if (!CollectionUtils.isEmpty(interestedCategoryIds)) {
            PageHelper.startPage(pageNum, pageSize);
            PmsProductExample example = new PmsProductExample();
            example.createCriteria()
                    .andDeleteStatusEqualTo(0)
                    .andPublishStatusEqualTo(1)
                    .andProductCategoryIdIn(interestedCategoryIds);
            example.setOrderByClause("sale desc"); // 按销量排序
            return productMapper.selectByExample(example);
        }
        
        // 如果没有足够的用户行为数据，返回热门商品
        return getHotProducts(pageNum, pageSize);
    }

    @Override
    public List<PmsProduct> getProductRecommendations(Long productId, Integer pageNum, Integer pageSize) {
        // 获取当前商品信息
        PmsProduct currentProduct = productMapper.selectByPrimaryKey(productId);
        if (currentProduct == null) {
            return new ArrayList<>();
        }
        
        // 获取商品的分类ID和品牌ID
        Long categoryId = currentProduct.getProductCategoryId();
        Long brandId = currentProduct.getBrandId();
        
        // 首先尝试推荐相同品牌和分类的商品
        PageHelper.startPage(pageNum, pageSize);
        PmsProductExample example = new PmsProductExample();
        example.createCriteria()
                .andDeleteStatusEqualTo(0)
                .andPublishStatusEqualTo(1)
                .andProductCategoryIdEqualTo(categoryId)
                .andBrandIdEqualTo(brandId)
                .andIdNotEqualTo(productId);
        example.setOrderByClause("sale desc"); // 按销量排序
        
        List<PmsProduct> similarProducts = productMapper.selectByExample(example);
        
        // 如果相同品牌和分类的商品不足，再推荐相同分类的商品
        if (CollectionUtils.isEmpty(similarProducts)) {
            example = new PmsProductExample();
            example.createCriteria()
                    .andDeleteStatusEqualTo(0)
                    .andPublishStatusEqualTo(1)
                    .andProductCategoryIdEqualTo(categoryId)
                    .andIdNotEqualTo(productId);
            example.setOrderByClause("sale desc");
            
            similarProducts = productMapper.selectByExample(example);
        }
        
        return similarProducts;
    }

    @Override
    public AIShoppingGuideResponse handleUserQuery(Long memberId, String query) {
        // 简单的关键词匹配回答
        AIShoppingGuideResponse response = new AIShoppingGuideResponse();
        response.setAnswer(generateAnswerBasedOnQuery(query));
        
        // 根据查询关键词推荐相关商品
        List<PmsProduct> recommendedProducts = searchProductsByQuery(query, 1, 5);
        response.setRecommendedProducts(recommendedProducts);
        
        return response;
    }

    @Override
    public AIShoppingGuideResponse handleAfterSaleQuery(Long memberId, Long orderId, String query) {
        AIShoppingGuideResponse response = new AIShoppingGuideResponse();
        
        // 获取订单详情
        OmsOrderDetail orderDetail = portalOrderService.detail(orderId);
        if (orderDetail == null) {
            response.setAnswer("很抱歉，没有找到您的订单信息。");
            return response;
        }
        
        // 简单的售后问题回答
        String answer = generateAfterSaleAnswer(query, orderDetail);
        response.setAnswer(answer);
        
        return response;
    }

    @Override
    public String analyzeBrowseHistory(Long memberId) {
        // 获取用户浏览历史
        List<MemberReadHistory> readHistoryList = memberReadHistoryService.list(1, 100).getContent();
        
        if (CollectionUtils.isEmpty(readHistoryList)) {
            return "您还没有浏览记录。";
        }
        
        // 分析浏览历史，统计感兴趣的商品分类
        Map<Long, Long> categoryCountMap = readHistoryList.stream()
                .map(MemberReadHistory::getProductId)
                .map(productId -> {
                    PmsProduct product = productMapper.selectByPrimaryKey(productId);
                    return product != null ? product.getProductCategoryId() : null;
                })
                .filter(categoryId -> categoryId != null)
                .collect(Collectors.groupingBy(categoryId -> categoryId, Collectors.counting()));
        
        // 找出最感兴趣的分类
        List<Map.Entry<Long, Long>> sortedCategories = categoryCountMap.entrySet().stream()
                .sorted(valueComparator)
                .collect(Collectors.toList());
        
        // 生成分析报告
        StringBuilder analysis = new StringBuilder("您最近浏览了多种商品，主要关注的商品分类有：");
        for (int i = 0; i < Math.min(3, sortedCategories.size()); i++) {
            Long categoryId = sortedCategories.get(i).getKey();
            PmsProductCategory category = productCategoryMapper.selectByPrimaryKey(categoryId);
            if (category != null) {
                analysis.append(category.getName()).append("、");
            }
        }
        
        // 去掉最后一个顿号
        if (analysis.length() > 0 && analysis.charAt(analysis.length() - 1) == '、') {
            analysis.deleteCharAt(analysis.length() - 1);
        }
        
        analysis.append("。");
        
        // 提供个性化建议
        if (!sortedCategories.isEmpty()) {
            Long topCategoryId = sortedCategories.get(0).getKey();
            PmsProductCategory topCategory = productCategoryMapper.selectByPrimaryKey(topCategoryId);
            if (topCategory != null) {
                analysis.append("为您推荐一些“")
                        .append(topCategory.getName())
                        .append("”类的热门商品，希望您喜欢！");
            }
        }
        
        return analysis.toString();
    }
    
    /**
     * 分析用户兴趣爱好，获取感兴趣的商品分类
     */
    private List<Long> analyzeUserInterests(List<MemberReadHistory> readHistoryList, List<OmsOrderDetail> orderDetailList) {
        List<Long> interestedCategoryIds = new ArrayList<>();
        
        // 从浏览历史中提取感兴趣的分类
        if (!CollectionUtils.isEmpty(readHistoryList)) {
            interestedCategoryIds.addAll(readHistoryList.stream()
                    .map(MemberReadHistory::getProductId)
                    .map(productId -> {
                        PmsProduct product = productMapper.selectByPrimaryKey(productId);
                        return product != null ? product.getProductCategoryId() : null;
                    })
                    .filter(categoryId -> categoryId != null)
                    .collect(Collectors.toList()));
        }
        
        // 从购买历史中提取感兴趣的分类
        if (!CollectionUtils.isEmpty(orderDetailList)) {
            interestedCategoryIds.addAll(orderDetailList.stream()
                    .flatMap(orderDetail -> orderDetail.getOrderItemList().stream())
                    .map(item -> {
                        PmsProduct product = productMapper.selectByPrimaryKey(item.getProductId());
                        return product != null ? product.getProductCategoryId() : null;
                    })
                    .filter(categoryId -> categoryId != null)
                    .collect(Collectors.toList()));
        }
        
        // 去重并返回
        return interestedCategoryIds.stream().distinct().collect(Collectors.toList());
    }
    
    /**
     * 获取热门商品
     */
    private List<PmsProduct> getHotProducts(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        PmsProductExample example = new PmsProductExample();
        example.createCriteria()
                .andDeleteStatusEqualTo(0)
                .andPublishStatusEqualTo(1);
        example.setOrderByClause("sale desc");
        return productMapper.selectByExample(example);
    }
    
    /**
     * 根据查询关键词生成回答
     */
    private String generateAnswerBasedOnQuery(String query) {
        String lowerQuery = query.toLowerCase();
        
        if (lowerQuery.contains("帮助") || lowerQuery.contains("支持") || lowerQuery.contains("使用")) {
            return "您好！我是您的专属导购AI，我可以为您提供商品推荐、搭配建议和售后咨询等服务。您可以问我：\n1. 推荐一些热门商品\n2. 这件商品有什么搭配建议？\n3. 我的订单什么时候发货？\n4. 如何申请退货？";
        } else if (lowerQuery.contains("推荐") || lowerQuery.contains("介绍")) {
            return "好的，我会根据您的浏览和购买历史为您推荐个性化的商品。";
        } else if (lowerQuery.contains("搭配") || lowerQuery.contains("怎么穿") || lowerQuery.contains("怎么搭")) {
            return "我可以为您提供商品搭配建议，请问您想了解哪件商品的搭配呢？";
        } else if (lowerQuery.contains("价格") || lowerQuery.contains("多少钱")) {
            return "商品的价格会根据不同的款式和促销活动有所变化，您可以查看商品详情页获取最新价格信息。";
        } else if (lowerQuery.contains("库存") || lowerQuery.contains("有没有货")) {
            return "商品的库存信息实时更新，您可以查看商品详情页获取最新库存状态。";
        } else if (lowerQuery.contains("物流") || lowerQuery.contains("快递") || lowerQuery.contains("配送")) {
            return "我们支持多种物流方式，具体配送时间和费用因地区而异。请您告诉我您的收货地址，我会为您查询最适合的物流方式。";
        } else if (lowerQuery.contains("退换货") || lowerQuery.contains("退款") || lowerQuery.contains("售后")) {
            return "我们支持7天无理由退换货。请您告诉我您的订单号，我会为您查询退换货流程。";
        } else if (lowerQuery.contains("优惠券") || lowerQuery.contains("促销") || lowerQuery.contains("折扣")) {
            return "我们经常有各种促销活动和优惠券发放。请您关注我们的首页和活动页面，或告诉我您想购买的商品类型，我会为您推荐当前的优惠活动。";
        } else if (lowerQuery.contains("尺寸") || lowerQuery.contains("大小")) {
            return "商品尺寸因款式而异。请您告诉我具体想了解哪款商品的尺寸信息，我会为您提供详细的尺寸表。";
        } else if (lowerQuery.contains("材质") || lowerQuery.contains("面料")) {
            return "商品材质因款式而异。请您告诉我具体想了解哪款商品的材质信息，我会为您提供详细的材质说明。";
        } else {
            return "感谢您的咨询，我会尽快为您解答。您也可以描述更详细的问题，以便我为您提供更准确的帮助。";
        }
    }
    
    /**
     * 根据查询关键词搜索商品
     */
    private List<PmsProduct> searchProductsByQuery(String query, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        PmsProductExample example = new PmsProductExample();
        example.createCriteria()
                .andDeleteStatusEqualTo(0)
                .andPublishStatusEqualTo(1)
                .andNameLike("%" + query + "%");
        example.setOrderByClause("sale desc");
        return productMapper.selectByExample(example);
    }
    
    /**
     * 生成售后问题回答
     */
    private String generateAfterSaleAnswer(String query, OmsOrderDetail orderDetail) {
        String lowerQuery = query.toLowerCase();
        
        if (lowerQuery.contains("发货") || lowerQuery.contains("物流") || lowerQuery.contains("运输")) {
            return "您好！您的订单（订单号：" + orderDetail.getOrderSn() + "）正在处理中，预计将在24小时内发货。发货后我们会通过短信通知您，请耐心等待。";
        } else if (lowerQuery.contains("收货") || lowerQuery.contains("到货") || lowerQuery.contains("什么时候到")) {
            return "您好！您的订单（订单号：" + orderDetail.getOrderSn() + "）预计将在" + 
                    getEstimatedDeliveryTime(orderDetail.getCreateTime()) + "送达。请保持联系电话畅通，以便快递员与您联系。";
        } else if (lowerQuery.contains("退货") || lowerQuery.contains("退款") || lowerQuery.contains("退换")) {
            return "您好！如果您需要退货或退款，请登录个人中心，在订单管理页面找到对应订单，点击"申请售后"按钮，按照提示填写相关信息即可。我们会尽快处理您的申请。";
        } else if (lowerQuery.contains("发票") || lowerQuery.contains("报销")) {
            return "您好！您的订单（订单号：" + orderDetail.getOrderSn() + "）的发票将在订单完成后7个工作日内寄出。如果您有特殊要求，请联系客服人员。";
        } else {
            return "感谢您的咨询，关于订单（订单号：" + orderDetail.getOrderSn() + "）的问题，我会尽快为您解答。您也可以描述更详细的问题，以便我为您提供更准确的帮助。";
        }
    }
    
    /**
     * 获取预计送达时间
     */
    private String getEstimatedDeliveryTime(Date orderCreateTime) {
        // 简单模拟预计送达时间，实际应根据物流信息计算
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(orderCreateTime);
        calendar.add(Calendar.DAY_OF_MONTH, 3); // 预计3天后送达
        
        return sdf.format(calendar.getTime());
    }
}