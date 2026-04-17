package com.jesse.onecake.controller;

import com.jesse.onecake.biz.AIService;
import com.jesse.onecake.biz.OrderBiz;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.controller.base.BaseController;
import com.jesse.onecake.entity.CakeOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "order")
public class OrderController extends BaseController<OrderBiz,CakeOrder> {

    @Autowired
    private AIService aiService;

    @RequestMapping(value = "/purchaseAll",method = RequestMethod.GET)
    public String purchaseAll (Model model) {
        return this.biz.purchaseAll(model);
    }

    @ResponseBody
    @RequestMapping(value = "/purchaseAll",method = RequestMethod.POST)
    public BaseResponse purchaseAllPost (
            @RequestParam(value = "cardMessage", required = false) String cardMessage,
            @RequestParam(value = "cardPrompt", required = false) String cardPrompt,
            Model model) {
        try {
            this.biz.purchaseAll(model, cardMessage, cardPrompt);
            return BaseResponse.succ();
        } catch (Exception e) {
            return BaseResponse.error(e.getMessage());
        }
    }

    @ResponseBody
    @RequestMapping(value = "/generate-card-message", method = RequestMethod.POST)
    public BaseResponse generateCardMessage(@RequestParam("prompt") String prompt) {
        try {
            String message = aiService.generateCardMessage(prompt);
            if (message == null || message.isEmpty()) {
                return BaseResponse.error("生成祝福语失败");
            }
            return BaseResponse.succ().withData(message);
        } catch (Exception e) {
            return BaseResponse.error("生成祝福语失败：" + e.getMessage());
        }
    }

    @RequestMapping(value = "/OrderDetail")
    public String getOrderDetail (Model model) {
        return this.biz.getOrderDetail(model);
    }

    @RequestMapping(value = "/cancelOrder/{orderId}")
    public String cancelOrder (@PathVariable("orderId")String orderId,Model model) {
        return this.biz.cancelOrder(orderId,model);
    }

    @RequestMapping(value = "/payOrder/{orderId}")
    public String payOrder (@PathVariable("orderId")String orderId,Model model) {
        return this.biz.payOrder(orderId,model);
    }
    @RequestMapping(value = "/deliveryOrder/{orderId}")
    public String deliveryOrder (@PathVariable("orderId")String orderId,Model model) {
        return this.biz.deliveryOrder(orderId,model);
    }
}
