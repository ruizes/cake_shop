package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.CakeBiz;
import com.jesse.onecake.biz.ManageBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.CakeOrder;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.enums.CakeEnum;
import com.jesse.onecake.mapper.CakeMapper;
import com.jesse.onecake.mapper.CakeOrderMapper;
import com.jesse.onecake.mapper.UserMapper;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/manage")
@CrossOrigin
public class ApiManageController {

    @Autowired
    private ManageBiz manageBiz;

    @Autowired
    private CakeBiz cakeBiz;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CakeMapper cakeMapper;

    @Autowired
    private CakeOrderMapper cakeOrderMapper;

    @Autowired
    private IdService idService;

    @GetMapping("/orders")
    public BaseResponse orderManage() {
        List<CakeOrder> cakeOrders = cakeOrderMapper.selectAll();
        return BaseResponse.succ().withData(cakeOrders);
    }

    @GetMapping("/users")
    public BaseResponse userManage() {
        List<User> users = userMapper.selectAll();
        return BaseResponse.succ().withData(users);
    }

    @GetMapping("/user/{userId}")
    public BaseResponse getUser(@PathVariable("userId") String userId) {
        User user = userMapper.selectByPrimaryKey(userId);
        return BaseResponse.succ().withData(user);
    }

    @PostMapping("/user/update")
    public BaseResponse updateUser(@RequestBody Map<String, Object> params) {
        String userId = (String) params.get("id");
        String userGroup = (String) params.get("userGroup");
        
        User user = new User();
        user.setId(Long.parseLong(userId));
        user.setName((String) params.get("name"));
        
        if (params.get("age") != null) {
            user.setAge(Integer.parseInt(params.get("age").toString()));
        }
        
        user.setPhone((String) params.get("phone"));
        user.setGender((String) params.get("gender"));
        user.setAddress((String) params.get("address"));
        user.setEmail((String) params.get("email"));

        User updateUser = manageBiz.selectById(user.getId());
        if (updateUser != null) {
            if (user.getName() != null) updateUser.setName(user.getName());
            if (user.getAge() != null) updateUser.setAge(user.getAge());
            if (user.getPhone() != null) updateUser.setPhone(user.getPhone());
            if (user.getGender() != null) updateUser.setGender(user.getGender());
            if (user.getAddress() != null) updateUser.setAddress(user.getAddress());
            if (user.getEmail() != null) updateUser.setEmail(user.getEmail());
            
            if ("ADMIN".equals(userGroup) || "on".equals(userGroup)) {
                updateUser.setUserGroup("ROLE_ADMIN");
            } else {
                updateUser.setUserGroup("ROLE_USER");
            }
            manageBiz.updateSelectiveById(updateUser);
        }
        return BaseResponse.succ().withData("更新成功");
    }

    @GetMapping("/products")
    public BaseResponse productManage() {
        List<Cake> cakes = cakeMapper.selectAll();
        return BaseResponse.succ().withData(cakes);
    }

    @GetMapping("/product/{productId}")
    public BaseResponse getProduct(@PathVariable("productId") String productId) {
        Cake cake = cakeMapper.selectByPrimaryKey(productId);
        return BaseResponse.succ().withData(cake);
    }

    @PostMapping("/product/save")
    public BaseResponse saveOrUpdateProduct(@RequestBody Map<String, Object> params) {
        Cake cake = new Cake();
        
        if (params.get("id") != null && !params.get("id").toString().isEmpty()) {
            cake.setId(Long.parseLong(params.get("id").toString()));
        }
        cake.setName((String) params.get("name"));
        cake.setCategory((String) params.get("category"));
        
        if (params.get("price") != null) {
            cake.setPrice(Double.parseDouble(params.get("price").toString()));
        }
        
        cake.setImg((String) params.get("img"));
        cake.setStatus((String) params.getOrDefault("status", "normal"));
        
        String isBanner = (String) params.get("isBanner");
        if ("on".equals(isBanner) || "true".equals(isBanner)) {
            cake.setBanner(CakeEnum.ON_BANNER.getValue());
        } else {
            cake.setBanner(CakeEnum.NOT_ON_BANNER.getValue());
        }

        String isOpportunity = (String) params.get("isOpportunity");
        if ("on".equals(isOpportunity) || "true".equals(isOpportunity)) {
            cake.setIsOpportunity("true");
        } else {
            cake.setIsOpportunity("false");
        }

        if (params.get("pointsExchange") != null) {
            cake.setPointsExchange(Integer.parseInt(params.get("pointsExchange").toString()));
        }

        if (params.get("discountPrice") != null) {
            cake.setDiscountPrice(Double.parseDouble(params.get("discountPrice").toString()));
        }

        if (params.get("discountStartHour") != null) {
            cake.setDiscountStartHour(Integer.parseInt(params.get("discountStartHour").toString()));
        }

        if (params.get("discountEndHour") != null) {
            cake.setDiscountEndHour(Integer.parseInt(params.get("discountEndHour").toString()));
        }

        if (cake.getId() == null) {
            cake.setId(idService.genId());
            cakeMapper.insertSelective(cake);
        } else {
            Cake existingCake = cakeMapper.selectByPrimaryKey(cake.getId().toString());
            if (existingCake != null) {
                if (cake.getName() != null) existingCake.setName(cake.getName());
                if (cake.getCategory() != null) existingCake.setCategory(cake.getCategory());
                if (cake.getPrice() != null) existingCake.setPrice(cake.getPrice());
                if (cake.getImg() != null) existingCake.setImg(cake.getImg());
                if (cake.getStatus() != null) existingCake.setStatus(cake.getStatus());
                if (cake.getBanner() != null) existingCake.setBanner(cake.getBanner());
                if (cake.getIsOpportunity() != null) existingCake.setIsOpportunity(cake.getIsOpportunity());
                if (cake.getPointsExchange() != null) existingCake.setPointsExchange(cake.getPointsExchange());
                if (cake.getDiscountPrice() != null) existingCake.setDiscountPrice(cake.getDiscountPrice());
                if (cake.getDiscountStartHour() != null) existingCake.setDiscountStartHour(cake.getDiscountStartHour());
                if (cake.getDiscountEndHour() != null) existingCake.setDiscountEndHour(cake.getDiscountEndHour());
                cakeMapper.updateByPrimaryKeySelective(existingCake);
            } else {
                cakeMapper.insertSelective(cake);
            }
        }
        return BaseResponse.succ().withData("保存成功");
    }

    @PostMapping("/product/status/{cakeId}")
    public BaseResponse disableOrNormalizeProduct(@PathVariable("cakeId") String cakeId) {
        String result = cakeBiz.disableOrNormalizeProduct(cakeId, null);
        return BaseResponse.succ().withData("状态更新成功");
    }

    @GetMapping("/statistics/weekSale")
    public BaseResponse weekSaleStatistics() {
        Map<Integer, Double> result = manageBiz.weekSaleStatistics();
        return BaseResponse.succ().withData(result);
    }
}
