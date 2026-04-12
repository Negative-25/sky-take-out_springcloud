package com.sky.constant;

public final class MqConstant {

    private MqConstant() {
    }

    public static final String SKY_TOPIC_EXCHANGE = "sky.topic.exchange";

    public static final String CACHE_EVICT_QUEUE = "sky.cache.evict.goods-query.queue";
    public static final String SHOP_STATUS_QUEUE = "sky.shop.status.goods-query.queue";
    public static final String ORDER_NOTICE_QUEUE = "sky.order.notice.admin-order.queue";

    public static final String CACHE_EVICT_ROUTING_KEY = "sky.cache.evict";
    public static final String SHOP_STATUS_ROUTING_KEY = "sky.shop.status";
    public static final String ORDER_NOTICE_ROUTING_KEY = "sky.order.notice";
}
