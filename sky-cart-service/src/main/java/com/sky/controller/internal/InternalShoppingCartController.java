package com.sky.controller.internal;

import com.sky.entity.ShoppingCart;
import com.sky.service.ShoppingCartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/carts")
public class InternalShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    public InternalShoppingCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping("/users/{userId}")
    public List<ShoppingCart> listByUserId(@PathVariable Long userId) {
        return shoppingCartService.listByUserId(userId);
    }

    @DeleteMapping("/users/{userId}")
    public void cleanByUserId(@PathVariable Long userId) {
        shoppingCartService.cleanByUserId(userId);
    }

    @PostMapping("/users/{userId}/batch")
    public void saveBatchByUserId(@PathVariable Long userId, @RequestBody List<ShoppingCart> shoppingCartList) {
        shoppingCartService.saveBatchByUserId(userId, shoppingCartList);
    }
}
