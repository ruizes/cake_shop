package com.jesse.onecake.controller;

import com.jesse.onecake.biz.OrderBiz;
import com.jesse.onecake.controller.base.BaseController;
import com.jesse.onecake.dto.OrderDetailDTO;
import com.jesse.onecake.entity.CakeOrder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(value = "order")
public class OrderController extends BaseController<OrderBiz,CakeOrder> {

    @RequestMapping(value = "/purchaseAll",method = RequestMethod.GET)
    public String purchaseAll (Model model) {
        return this.biz.purchaseAll(model);
    }

    @RequestMapping(value = "/purchaseAllWithDelivery", method = RequestMethod.POST)
    public String purchaseAllWithDelivery(
            @RequestParam("deliveryType") String deliveryType,
            @RequestParam(value = "cakeId", required = false) List<String> cakeIds,
            @RequestParam(value = "quantity", required = false) List<Integer> quantities,
            @RequestParam(value = "address", required = false) List<String> addresses,
            @RequestParam(value = "receiver", required = false) List<String> receivers,
            @RequestParam(value = "receiverPhone", required = false) List<String> receiverPhones,
            Model model) {
        
        List<OrderDetailDTO> detailDTOList = null;
        if (cakeIds != null && !cakeIds.isEmpty()) {
            detailDTOList = new java.util.ArrayList<>();
            for (int i = 0; i < cakeIds.size(); i++) {
                OrderDetailDTO dto = new OrderDetailDTO();
                dto.setCakeId(cakeIds.get(i));
                dto.setQuantity(quantities != null && i < quantities.size() ? quantities.get(i) : 1);
                dto.setAddress(addresses != null && i < addresses.size() ? addresses.get(i) : null);
                dto.setReceiver(receivers != null && i < receivers.size() ? receivers.get(i) : null);
                dto.setReceiverPhone(receiverPhones != null && i < receiverPhones.size() ? receiverPhones.get(i) : null);
                detailDTOList.add(dto);
            }
        }
        
        return this.biz.purchaseAllWithDeliveryType(model, deliveryType, detailDTOList);
    }

    @RequestMapping(value = "/OrderDetail")
    public String getOrderDetail (Model model) {
        return this.biz.getOrderDetail(model);
    }

    @RequestMapping(value = "/detail/{orderId}")
    public String getOrderDetailsByOrderId(@PathVariable("orderId") String orderId, Model model) {
        return this.biz.getOrderDetailsByOrderId(orderId, model);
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

    @RequestMapping(value = "/deliveryOrderDetail/{orderDetailId}")
    public String deliveryOrderDetail(@PathVariable("orderDetailId") String orderDetailId, Model model) {
        return this.biz.deliveryOrderDetail(orderDetailId, model);
    }

    @RequestMapping(value = "/receiveOrderDetail/{orderDetailId}")
    public String receiveOrderDetail(@PathVariable("orderDetailId") String orderDetailId, Model model) {
        return this.biz.receiveOrderDetail(orderDetailId, model);
    }

    @RequestMapping(value = "/manage/detail/{orderId}")
    public String getOrderDetailsForManage(@PathVariable("orderId") String orderId, Model model) {
        return this.biz.getOrderDetailsForManage(orderId, model);
    }
}
