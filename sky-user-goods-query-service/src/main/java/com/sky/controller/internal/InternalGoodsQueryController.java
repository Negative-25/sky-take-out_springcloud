package com.sky.controller.internal;

import com.sky.entity.Dish;
import com.sky.entity.Setmeal;
import com.sky.entity.ShoppingCart;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetMealMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/goods")
public class InternalGoodsQueryController {

    private final DishMapper dishMapper;
    private final SetMealMapper setMealMapper;

    public InternalGoodsQueryController(DishMapper dishMapper, SetMealMapper setMealMapper) {
        this.dishMapper = dishMapper;
        this.setMealMapper = setMealMapper;
    }

    @GetMapping("/dishes/{id}/snapshot")
    public ShoppingCart getDishSnapshot(@PathVariable Long id) {
        Dish dish = dishMapper.getById(id);
        if (dish == null) {
            return null;
        }
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setDishId(dish.getId());
        shoppingCart.setName(dish.getName());
        shoppingCart.setImage(dish.getImage());
        shoppingCart.setAmount(dish.getPrice());
        return shoppingCart;
    }

    @GetMapping("/setmeals/{id}/snapshot")
    public ShoppingCart getSetmealSnapshot(@PathVariable Long id) {
        Setmeal setmeal = setMealMapper.getById(id);
        if (setmeal == null) {
            return null;
        }
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setSetmealId(setmeal.getId());
        shoppingCart.setName(setmeal.getName());
        shoppingCart.setImage(setmeal.getImage());
        shoppingCart.setAmount(setmeal.getPrice());
        return shoppingCart;
    }
}
