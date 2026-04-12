package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.messaging.GoodsCacheProducer;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("admin/dish")
@Api(tags = "菜品相关接口")
@Slf4j
public class DishController {

    private final DishService dishService;
    private final RedisTemplate<Object, Object> redisTemplate;
    private final GoodsCacheProducer goodsCacheProducer;

    public DishController(DishService dishService,
                          RedisTemplate<Object, Object> redisTemplate,
                          GoodsCacheProducer goodsCacheProducer) {
        this.dishService = dishService;
        this.redisTemplate = redisTemplate;
        this.goodsCacheProducer = goodsCacheProducer;
    }

    @PostMapping
    @ApiOperation("新增菜品")
    public Result<?> save(@RequestBody DishDTO dishDTO) {
        log.info("save dish: {}", dishDTO);
        dishService.saveDishWithFlavor(dishDTO);
        String key = "dish_" + dishDTO.getCategoryId();
        cleanCache(key);
        goodsCacheProducer.sendCacheEvict(key, "dish created");
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("菜品分页查询")
    public Result<PageResult> pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        log.info("query dish page: {}", dishPageQueryDTO);
        return Result.success(dishService.pageQuery(dishPageQueryDTO));
    }

    @DeleteMapping
    @ApiOperation("菜品批量删除")
    public Result<?> delete(@RequestParam List<Long> ids) {
        log.info("delete dishes: {}", ids);
        dishService.deleteBatch(ids);
        cleanCache("dish_*");
        goodsCacheProducer.sendCacheEvict("dish_*", "dish deleted");
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据 id 查询菜品")
    public Result<DishVO> getById(@PathVariable Long id) {
        return Result.success(dishService.getByIdWithFlavor(id));
    }

    @PutMapping
    @ApiOperation("修改菜品")
    public Result<?> update(@RequestBody DishDTO dishDTO) {
        log.info("update dish: {}", dishDTO);
        dishService.updateWithFlavor(dishDTO);
        cleanCache("dish_*");
        goodsCacheProducer.sendCacheEvict("dish_*", "dish updated");
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("菜品起售停售")
    public Result<?> startOrStop(@PathVariable Integer status, Long id) {
        log.info("change dish status: {}, {}", status, id);
        dishService.stopOrStop(status, id);
        cleanCache("dish_*");
        goodsCacheProducer.sendCacheEvict("dish_*", "dish status changed");
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("根据分类 id 查询菜品")
    public Result<List<Dish>> list(Long categoryId) {
        return Result.success(dishService.list(categoryId));
    }

    private void cleanCache(String pattern) {
        Set<Object> keys = redisTemplate.keys(pattern);
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
    }
}
