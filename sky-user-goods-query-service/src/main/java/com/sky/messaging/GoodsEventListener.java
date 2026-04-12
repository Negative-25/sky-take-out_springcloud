package com.sky.messaging;

import com.sky.constant.MqConstant;
import com.sky.event.CacheEvictEvent;
import com.sky.event.ShopStatusEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@Slf4j
public class GoodsEventListener {

    public static final String SHOP_STATUS_KEY = "SHOP_STATUS";

    private final RedisTemplate<Object, Object> redisTemplate;

    public GoodsEventListener(RedisTemplate<Object, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @RabbitListener(queues = MqConstant.CACHE_EVICT_QUEUE)
    public void handleCacheEvict(CacheEvictEvent event) {
        if (event == null || event.getPattern() == null) {
            return;
        }
        Set<Object> keys = redisTemplate.keys(event.getPattern());
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
        log.info("goods cache evicted, pattern={}, reason={}", event.getPattern(), event.getReason());
    }

    @RabbitListener(queues = MqConstant.SHOP_STATUS_QUEUE)
    public void handleShopStatus(ShopStatusEvent event) {
        if (event == null || event.getStatus() == null) {
            return;
        }
        redisTemplate.opsForValue().set(SHOP_STATUS_KEY, event.getStatus());
        log.info("shop status synced to goods-query, status={}", event.getStatus());
    }
}
