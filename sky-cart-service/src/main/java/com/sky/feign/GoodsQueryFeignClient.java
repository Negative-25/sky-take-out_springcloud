package com.sky.feign;

import com.sky.entity.ShoppingCart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "sky-user-goods-query-service")
public interface GoodsQueryFeignClient {

    @GetMapping("/internal/goods/dishes/{id}/snapshot")
    ShoppingCart getDishSnapshot(@PathVariable("id") Long id);

    @GetMapping("/internal/goods/setmeals/{id}/snapshot")
    ShoppingCart getSetmealSnapshot(@PathVariable("id") Long id);
}
