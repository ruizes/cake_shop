package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.OrderBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.entity.CakeOrder;
import com.jesse.onecake.entity.OrderDetail;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.mapper.OrderDetailMapper;
import com.jesse.onecake.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

@RestController
@RequestMapping("/api/order")
@CrossOrigin
public class ApiOrderController {

    @Autowired
    private OrderBiz orderBiz;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @PostMapping("/purchaseAll")
    public BaseResponse purchaseAll() {
        User user = userMapper.findByName(UserUtils.getUserName());
        try {
            orderBiz.purchaseAll(null);
            return BaseResponse.succ().withData("订单创建成功");
        } catch (Exception e) {
            return BaseResponse.error("订单创建失败: " + e.getMessage());
        }
    }

    @GetMapping("/list")
    public BaseResponse getOrderList() {
        User user = userMapper.findByName(UserUtils.getUserName());
        Example example = new Example(CakeOrder.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("userId", user.getId());
        List<CakeOrder> cakeOrders = orderBiz.selectByExample(example);
        return BaseResponse.succ().withData(cakeOrders);
    }

    @GetMapping("/detail")
    public BaseResponse getOrderDetail() {
        User user = userMapper.findByName(UserUtils.getUserName());
        List<OrderDetail> orderDetail = orderDetailMapper.getOrderDetail(user.getId().toString());
        return BaseResponse.succ().withData(orderDetail);
    }

    @GetMapping("/info")
    public BaseResponse getOrderInfos() {
        User user = userMapper.findByName(UserUtils.getUserName());
        
        Example example = new Example(CakeOrder.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "TO_BE_PAID");
        criteria.andEqualTo("userId", user.getId());
        List<CakeOrder> toBePaidOrders = orderBiz.selectByExample(example);

        Example example2 = new Example(CakeOrder.class);
        Example.Criteria criteria2 = example2.createCriteria();
        criteria2.andEqualTo("status", "PAID");
        criteria2.andEqualTo("userId", user.getId());
        List<CakeOrder> paidOrders = orderBiz.selectByExample(example2);

        Map<String, Object> result = new HashMap<>();
        result.put("toBePaidOrders", toBePaidOrders);
        result.put("paidOrders", paidOrders);
        return BaseResponse.succ().withData(result);
    }

    @PostMapping("/cancel/{orderId}")
    public BaseResponse cancelOrder(@PathVariable("orderId") String orderId) {
        try {
            orderBiz.cancelOrder(orderId, null);
            return BaseResponse.succ().withData("订单取消成功");
        } catch (Exception e) {
            return BaseResponse.error("取消失败: " + e.getMessage());
        }
    }

    @PostMapping("/pay/{orderId}")
    public BaseResponse payOrder(@PathVariable("orderId") String orderId) {
        try {
            orderBiz.payOrder(orderId, null);
            return BaseResponse.succ().withData("支付成功");
        } catch (Exception e) {
            return BaseResponse.error("支付失败: " + e.getMessage());
        }
    }

    @PostMapping("/delivery/{orderId}")
    public BaseResponse deliveryOrder(@PathVariable("orderId") String orderId) {
        try {
            orderBiz.deliveryOrder(orderId, null);
            return BaseResponse.succ().withData("发货成功");
        } catch (Exception e) {
            return BaseResponse.error("发货失败: " + e.getMessage());
        }
    }
}
