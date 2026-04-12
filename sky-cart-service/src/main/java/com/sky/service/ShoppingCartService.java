package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;

import java.util.List;

public interface ShoppingCartService {
    void add(ShoppingCartDTO shoppingCartDTO);

    List<ShoppingCart> showShoppingCart();

    void cleanShoppingCart();

    void subShoppingCart(ShoppingCartDTO shoppingCartDTO);

    List<ShoppingCart> listByUserId(Long userId);

    void cleanByUserId(Long userId);

    void saveBatchByUserId(Long userId, List<ShoppingCart> shoppingCartList);
}
