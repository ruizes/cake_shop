package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.CakeBiz;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.enums.CakeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

@RestController
@RequestMapping("/api/cake")
@CrossOrigin
public class ApiCakeController {

    @Autowired
    private CakeBiz cakeBiz;

    @GetMapping("/home")
    public BaseResponse home() {
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("banner", CakeEnum.ON_BANNER.getValue());
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        List<Cake> bannerList = cakeBiz.selectByExample(example);
        return BaseResponse.succ().withData(bannerList);
    }

    @GetMapping("/list")
    public BaseResponse listAll() {
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        List<Cake> cakes = cakeBiz.selectByExample(example);
        if (cakes != null) {
            cakes.sort(Comparator.comparing(Cake::getName));
        }
        return BaseResponse.succ().withData(cakes);
    }

    @GetMapping("/{id}")
    public BaseResponse getById(@PathVariable("id") Long id) {
        Cake cake = cakeBiz.selectById(id);
        if (cake == null) {
            return BaseResponse.error("商品不存在");
        }
        return BaseResponse.succ().withData(cake);
    }

    @PostMapping("/searchByCategory")
    public BaseResponse searchByCategory(@RequestParam(required = false) String queryCategory) {
        if ("".equals(queryCategory) || queryCategory == null) {
            return listAll();
        }

        String[] category = queryCategory.split(",");
        List<String> list = Arrays.asList(category);
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andIn("category", list);
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        List<Cake> cakes = cakeBiz.selectByExample(example);
        if (cakes != null) {
            cakes.sort(Comparator.comparing(Cake::getName));
        }
        return BaseResponse.succ().withData(cakes);
    }

    @PostMapping("/search")
    public BaseResponse searchProduct(@RequestParam String name) {
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andLike("name", "%" + name + "%");
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        List<Cake> cakes = cakeBiz.selectByExample(example);
        return BaseResponse.succ().withData(cakes);
    }

    @GetMapping("/categories")
    public BaseResponse getCategories() {
        Example example = new Example(Cake.class);
        example.selectProperties("category");
        example.setDistinct(true);
        List<Cake> cakes = cakeBiz.selectByExample(example);
        Set<String> categories = new LinkedHashSet<>();
        for (Cake cake : cakes) {
            if (cake.getCategory() != null && !cake.getCategory().isEmpty()) {
                categories.add(cake.getCategory());
            }
        }
        return BaseResponse.succ().withData(new ArrayList<>(categories));
    }
}
