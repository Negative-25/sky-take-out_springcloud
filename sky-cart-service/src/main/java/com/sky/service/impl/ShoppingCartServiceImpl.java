package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.feign.GoodsQueryFeignClient;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.service.ShoppingCartService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final ShoppingCartMapper shoppingCartMapper;
    private final GoodsQueryFeignClient goodsQueryFeignClient;

    public ShoppingCartServiceImpl(ShoppingCartMapper shoppingCartMapper, GoodsQueryFeignClient goodsQueryFeignClient) {
        this.shoppingCartMapper = shoppingCartMapper;
        this.goodsQueryFeignClient = goodsQueryFeignClient;
    }

    @Override
    public void add(ShoppingCartDTO shoppingCartDTO) {
        ShoppingCart shoppingCart = new ShoppingCart();
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        Long userId = BaseContext.getCurrentId();
        shoppingCart.setUserId(userId);
        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);

        if (list != null && !list.isEmpty()) {
            ShoppingCart cart = list.get(0);
            cart.setNumber(cart.getNumber() + 1);
            shoppingCartMapper.updateNumberById(cart);
            return;
        }

        Long dishId = shoppingCart.getDishId();
        if (dishId != null) {
            ShoppingCart dishSnapshot = goodsQueryFeignClient.getDishSnapshot(dishId);
            if (dishSnapshot == null) {
                throw new IllegalArgumentException("dish not found: " + dishId);
            }
            shoppingCart.setName(dishSnapshot.getName());
            shoppingCart.setImage(dishSnapshot.getImage());
            shoppingCart.setAmount(dishSnapshot.getAmount());
        } else {
            Long setmealId = shoppingCart.getSetmealId();
            ShoppingCart setmealSnapshot = goodsQueryFeignClient.getSetmealSnapshot(setmealId);
            if (setmealSnapshot == null) {
                throw new IllegalArgumentException("setmeal not found: " + setmealId);
            }
            shoppingCart.setName(setmealSnapshot.getName());
            shoppingCart.setImage(setmealSnapshot.getImage());
            shoppingCart.setAmount(setmealSnapshot.getAmount());
        }

        shoppingCart.setNumber(1);
        shoppingCart.setCreateTime(LocalDateTime.now());
        shoppingCartMapper.insert(shoppingCart);
    }

    @Override
    public List<ShoppingCart> showShoppingCart() {
        return listByUserId(BaseContext.getCurrentId());
    }

    @Override
    public void cleanShoppingCart() {
        cleanByUserId(BaseContext.getCurrentId());
    }

    @Override
    public void subShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        ShoppingCart shoppingCart = new ShoppingCart();
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        shoppingCart.setUserId(BaseContext.getCurrentId());

        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);
        if (list != null && !list.isEmpty()) {
            shoppingCart = list.get(0);
            Integer number = shoppingCart.getNumber();
            if (number > 1) {
                shoppingCart.setNumber(number - 1);
                shoppingCartMapper.updateNumberById(shoppingCart);
            } else {
                shoppingCartMapper.deleteById(shoppingCart.getId());
            }
        }
    }

    @Override
    public List<ShoppingCart> listByUserId(Long userId) {
        ShoppingCart shoppingCart = ShoppingCart.builder().userId(userId).build();
        return shoppingCartMapper.list(shoppingCart);
    }

    @Override
    public void cleanByUserId(Long userId) {
        shoppingCartMapper.deleteByUserId(userId);
    }

    @Override
    public void saveBatchByUserId(Long userId, List<ShoppingCart> shoppingCartList) {
        if (shoppingCartList == null || shoppingCartList.isEmpty()) {
            return;
        }
        shoppingCartList.forEach(item -> {
            item.setId(null);
            item.setUserId(userId);
            item.setCreateTime(LocalDateTime.now());
        });
        shoppingCartMapper.insertBatch(shoppingCartList);
    }
}
