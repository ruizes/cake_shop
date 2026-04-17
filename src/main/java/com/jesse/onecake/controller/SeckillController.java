package com.jesse.onecake.controller;

import com.jesse.onecake.biz.SeckillBiz;
import com.jesse.onecake.common.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/seckill")
public class SeckillController {

    @Autowired
    private SeckillBiz seckillBiz;

    @PermitAll
    @GetMapping("/list")
    public String listActiveSeckills(Model model) {
        return seckillBiz.listActiveSeckills(model);
    }

    @PermitAll
    @GetMapping("/detail/{seckillCakeId}")
    public String getSeckillDetail(@PathVariable("seckillCakeId") String seckillCakeId, Model model) {
        return seckillBiz.getSeckillPage(seckillCakeId, model);
    }

    @PostMapping("/doSeckill/{seckillCakeId}")
    @ResponseBody
    public BaseResponse doSeckill(@PathVariable("seckillCakeId") String seckillCakeId) {
        Map<String, Object> result = seckillBiz.doSeckill(seckillCakeId);
        boolean success = (Boolean) result.get("success");
        String message = (String) result.get("message");
        
        if (success) {
            return BaseResponse.succ().withData(result);
        } else {
            return BaseResponse.error(message).withData(result);
        }
    }

    @GetMapping("/stock/{seckillCakeId}")
    @ResponseBody
    public BaseResponse getStock(@PathVariable("seckillCakeId") String seckillCakeId) {
        int stock = seckillBiz.getStockFromCache(seckillCakeId);
        Map<String, Object> data = new HashMap<>();
        data.put("stock", stock);
        return BaseResponse.succ().withData(data);
    }

    @PostMapping("/pay/{seckillOrderId}")
    public String paySeckillOrder(@PathVariable("seckillOrderId") String seckillOrderId, Model model) {
        return seckillBiz.paySeckillOrder(seckillOrderId, model);
    }

    @GetMapping("/orders")
    public String getUserSeckillOrders(Model model) {
        return seckillBiz.getUserSeckillOrders(model);
    }

    @PermitAll
    @PostMapping("/preheat")
    @ResponseBody
    public BaseResponse preheatSeckill() {
        seckillBiz.preheatSeckillToRedis();
        Map<String, Object> data = new HashMap<>();
        data.put("result", "success");
        return BaseResponse.succ().withData(data);
    }
}
