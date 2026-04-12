package com.sky.messaging;

import com.sky.constant.MqConstant;
import com.sky.event.CacheEvictEvent;
import com.sky.event.ShopStatusEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class GoodsCacheProducer {

    private final RabbitTemplate rabbitTemplate;

    public GoodsCacheProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendCacheEvict(String pattern, String reason) {
        CacheEvictEvent event = CacheEvictEvent.builder()
                .pattern(pattern)
                .reason(reason)
                .build();
        rabbitTemplate.convertAndSend(MqConstant.SKY_TOPIC_EXCHANGE, MqConstant.CACHE_EVICT_ROUTING_KEY, event);
    }

    public void sendShopStatus(Integer status) {
        ShopStatusEvent event = ShopStatusEvent.builder()
                .status(status)
                .build();
        rabbitTemplate.convertAndSend(MqConstant.SKY_TOPIC_EXCHANGE, MqConstant.SHOP_STATUS_ROUTING_KEY, event);
    }
}
