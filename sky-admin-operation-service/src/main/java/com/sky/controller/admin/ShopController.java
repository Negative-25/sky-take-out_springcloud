package com.sky.controller.admin;

import com.sky.messaging.GoodsCacheProducer;
import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController("adminShopController")
@RequestMapping("/admin/shop")
@Api(tags = "店铺相关接口")
@Slf4j
public class ShopController {

    public static final String KEY = "SHOP_STATUS";

    private final RedisTemplate<Object, Object> redisTemplate;
    private final GoodsCacheProducer goodsCacheProducer;

    public ShopController(RedisTemplate<Object, Object> redisTemplate, GoodsCacheProducer goodsCacheProducer) {
        this.redisTemplate = redisTemplate;
        this.goodsCacheProducer = goodsCacheProducer;
    }

    @PutMapping("/{status}")
    @ApiOperation("修改店铺状态")
    public Result<?> setStatus(@PathVariable Integer status) {
        log.info("change shop status: {}", status);
        redisTemplate.opsForValue().set(KEY, status);
        goodsCacheProducer.sendShopStatus(status);
        return Result.success();
    }

    @GetMapping("/status")
    @ApiOperation("管理端获取店铺状态")
    public Result<Integer> getStatus() {
        Integer status = (Integer) redisTemplate.opsForValue().get(KEY);
        return Result.success(status);
    }
}
