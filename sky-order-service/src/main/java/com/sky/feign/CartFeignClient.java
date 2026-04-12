package com.sky.feign;

import com.sky.entity.ShoppingCart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "sky-cart-service")
public interface CartFeignClient {

    @GetMapping("/internal/carts/users/{userId}")
    List<ShoppingCart> listByUserId(@PathVariable("userId") Long userId);

    @DeleteMapping("/internal/carts/users/{userId}")
    void cleanByUserId(@PathVariable("userId") Long userId);

    @PostMapping("/internal/carts/users/{userId}/batch")
    void saveBatchByUserId(@PathVariable("userId") Long userId, @RequestBody List<ShoppingCart> shoppingCartList);
}
