package com.jesse.onecake.biz;

import com.jesse.onecake.dto.OrderDetailDTO;
import com.jesse.onecake.enums.DeliveryTypeEnum;
import com.jesse.onecake.enums.OrderStatusEnum;
import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.*;
import com.jesse.onecake.mapper.*;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import tk.mybatis.mapper.entity.Example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class OrderBiz extends BaseBiz<CakeOrderMapper, CakeOrder> {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private CartDetailMapper cartDetailMapper;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private IdService idService;
    @Autowired
    private CakeMapper cakeMapper;
    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Transactional
    public String purchaseAll(Model model) {
        return purchaseAllWithDeliveryType(model, DeliveryTypeEnum.TOGETHER.getValue(), null);
    }

    @Transactional
    public String purchaseAllWithDeliveryType(Model model, String deliveryType, List<OrderDetailDTO> detailDTOList) {
        User user = userMapper.findByName(UserUtils.getUserName());
        Cart cart = cartMapper.findCartByUserId(user.getId().toString());
        if (cart == null) {
            model.addAttribute("cartList",new ArrayList());
           return "checkout";
        }

        CakeOrder order = new CakeOrder();
        order.setUserId(user.getId().toString());
        order.setStatus(OrderStatusEnum.TO_BE_PAID.getValue());
        order.setReceiveStatus(OrderStatusEnum.NOT_RECEIVED.getValue());
        order.setDeliveryType(deliveryType);
        order.setCreateTime(new Date());
        order.setCreateUser(user.getUsername());
        order.setId(idService.genId());

        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        
        if (DeliveryTypeEnum.SEPARATE.getValue().equals(deliveryType) && !CollectionUtils.isEmpty(detailDTOList)) {
            for (OrderDetailDTO dto : detailDTOList) {
                for (CartDetail cartDetail : cartDetails) {
                    if (cartDetail.getCakeId().equals(dto.getCakeId())) {
                        OrderDetail orderDetail = createOrderDetail(order, cartDetail, user, dto);
                        this.orderDetailMapper.insertSelective(orderDetail);
                        break;
                    }
                }
            }
        } else {
            for (CartDetail cartDetail : cartDetails) {
                OrderDetail orderDetail = createOrderDetail(order, cartDetail, user, null);
                this.orderDetailMapper.insertSelective(orderDetail);
            }
        }

        this.insertSelective(order);

        Cart removeCart = cartMapper.findCartByUserId(user.getId().toString());
        cartMapper.deleteByPrimaryKey(removeCart);
        cartDetails.forEach(cartDetail -> {
            cartDetailMapper.deleteByPrimaryKey(cartDetail);
        });

        return getOrder(model);
    }

    private OrderDetail createOrderDetail(CakeOrder order, CartDetail cartDetail, User user, OrderDetailDTO dto) {
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setOrderId(order.getId().toString());
        orderDetail.setCakeId(cartDetail.getCakeId());
        orderDetail.setQuantity(cartDetail.getQuantity());
        Cake cake = cakeMapper.selectByPrimaryKey(cartDetail.getCakeId());
        orderDetail.setPrice(cake.getPrice());
        
        if (dto != null && StringUtils.hasText(dto.getAddress())) {
            orderDetail.setAddress(dto.getAddress());
            orderDetail.setReceiver(dto.getReceiver());
            orderDetail.setReceiverPhone(dto.getReceiverPhone());
        } else {
            orderDetail.setAddress(user.getAddress());
            orderDetail.setReceiver(user.getName());
            orderDetail.setReceiverPhone(user.getPhone());
        }
        
        orderDetail.setDeliveryStatus(OrderStatusEnum.NOT_RECEIVED.getValue());
        orderDetail.setId(idService.genId());
        orderDetail.setCreateDate(new Date());
        return orderDetail;
    }

    public String getOrderDetail(Model model) {
        User user = userMapper.findByName(UserUtils.getUserName());
        List<OrderDetail> orderDetail = this.orderDetailMapper.getOrderDetail(user.getId().toString());
        model.addAttribute("orderList", orderDetail);
        return "/user/order";
    }

    public String getOrderDetailsByOrderId(String orderId, Model model) {
        List<OrderDetail> orderDetails = this.orderDetailMapper.getOrderDetailByOrderId(orderId);
        model.addAttribute("orderDetailList", orderDetails);
        CakeOrder order = this.selectById(orderId);
        model.addAttribute("order", order);
        return "/user/order-detail";
    }

    public String getOrder(Model model) {
        User user = userMapper.findByName(UserUtils.getUserName());
        Example example = new Example(CakeOrder.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("userId",user.getId());
        example.setOrderByClause("create_time desc");
        List<CakeOrder> cakeOrders = this.selectByExample(example);
        model.addAttribute("orderList", cakeOrders);
        return "/user/order";
    }

    @Transactional
    public String cancelOrder(String orderId, Model model) {
        CakeOrder cakeOrder = this.selectById(orderId);
        User user = userMapper.findByName(UserUtils.getUserName());
        if(cakeOrder.getStatus().equals(OrderStatusEnum.PAID.getValue())) {
            cakeOrder.setReceiveStatus(OrderStatusEnum.PAIDCANCELED.getValue());
            cakeOrder.setUpdateUser(user.getUsername());
            cakeOrder.setUpdateTime(new Date());
            this.updateById(cakeOrder);
            return "redirect:/manage/order-manage";
        } else {
            cakeOrder.setStatus(OrderStatusEnum.CANCELED.getValue());
            cakeOrder.setUpdateUser(user.getUsername());
            cakeOrder.setUpdateTime(new Date());
            this.updateById(cakeOrder);
            return getOrder(model);
        }
    }

    public String payOrder(String orderId, Model model) {
        CakeOrder cakeOrder = this.selectById(orderId);
        User user = userMapper.findByName(UserUtils.getUserName());
        cakeOrder.setStatus(OrderStatusEnum.PAID.getValue());
        cakeOrder.setReceiveStatus(OrderStatusEnum.NOT_RECEIVED.getValue());
        cakeOrder.setUpdateUser(user.getUsername());
        cakeOrder.setUpdateTime(new Date());
        this.updateById(cakeOrder);

        return getOrderInfos(model);
    }

    public String getOrderInfos(Model model) {
        User user = userMapper.findByName(UserUtils.getUserName());
        Example example = new Example(CakeOrder.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status","TO_BE_PAID");
        criteria.andEqualTo("userId",user.getId());
        example.setOrderByClause("create_time desc");
        List<CakeOrder> cakeOrders = this.selectByExample(example);

        Example example2 = new Example(CakeOrder.class);
        Example.Criteria criteria2 = example2.createCriteria();
        criteria2.andEqualTo("status","PAID");
        criteria2.andEqualTo("userId",user.getId());
        example2.setOrderByClause("create_time desc");
        List<CakeOrder> receiveOrderList  = this.selectByExample(example2);

        model.addAttribute("orderList",cakeOrders);
        model.addAttribute("receiveOrderList",receiveOrderList);
        return "/user/member";
    }

    public String deliveryOrder(String orderId, Model model) {
        CakeOrder cakeOrder = this.selectById(orderId);
        User user = userMapper.findByName(UserUtils.getUserName());
        
        if (DeliveryTypeEnum.SEPARATE.getValue().equals(cakeOrder.getDeliveryType())) {
            List<OrderDetail> orderDetails = orderDetailMapper.getOrderDetailByOrderId(orderId);
            for (OrderDetail detail : orderDetails) {
                if (OrderStatusEnum.NOT_RECEIVED.getValue().equals(detail.getDeliveryStatus())) {
                    detail.setDeliveryStatus(OrderStatusEnum.DELIVERING.getValue());
                    detail.setDeliveryTime(new Date());
                    detail.setUpdateDate(new Date());
                    orderDetailMapper.updateByPrimaryKeySelective(detail);
                }
            }
            cakeOrder.setReceiveStatus(OrderStatusEnum.DELIVERING.getValue());
            cakeOrder.setDeliveryId(user.getId().toString());
            cakeOrder.setDeliveryTime(new Date());
            cakeOrder.setDeliveryUser(user.getUsername());
            this.updateById(cakeOrder);
        } else {
            cakeOrder.setReceiveStatus(OrderStatusEnum.DELIVERING.getValue());
            cakeOrder.setDeliveryId(user.getId().toString());
            cakeOrder.setDeliveryTime(new Date());
            cakeOrder.setDeliveryUser(user.getUsername());
            this.updateById(cakeOrder);
            
            List<OrderDetail> orderDetails = orderDetailMapper.getOrderDetailByOrderId(orderId);
            for (OrderDetail detail : orderDetails) {
                detail.setDeliveryStatus(OrderStatusEnum.DELIVERING.getValue());
                detail.setDeliveryTime(new Date());
                detail.setUpdateDate(new Date());
                orderDetailMapper.updateByPrimaryKeySelective(detail);
            }
        }
        
        List<CakeOrder> cakeOrders = this.selectAll();
        model.addAttribute("orderList",cakeOrders);
        return "manage/order-manage";
    }

    @Transactional
    public String deliveryOrderDetail(String orderDetailId, Model model) {
        OrderDetail orderDetail = orderDetailMapper.selectByPrimaryKey(orderDetailId);
        User user = userMapper.findByName(UserUtils.getUserName());
        
        orderDetail.setDeliveryStatus(OrderStatusEnum.DELIVERING.getValue());
        orderDetail.setDeliveryTime(new Date());
        orderDetail.setUpdateDate(new Date());
        orderDetailMapper.updateByPrimaryKeySelective(orderDetail);
        
        CakeOrder cakeOrder = this.selectById(orderDetail.getOrderId());
        List<OrderDetail> allDetails = orderDetailMapper.getOrderDetailByOrderId(orderDetail.getOrderId());
        
        boolean allDelivering = true;
        for (OrderDetail detail : allDetails) {
            if (OrderStatusEnum.NOT_RECEIVED.getValue().equals(detail.getDeliveryStatus())) {
                allDelivering = false;
                break;
            }
        }
        
        if (allDelivering && OrderStatusEnum.NOT_RECEIVED.getValue().equals(cakeOrder.getReceiveStatus())) {
            cakeOrder.setReceiveStatus(OrderStatusEnum.DELIVERING.getValue());
            cakeOrder.setDeliveryId(user.getId().toString());
            cakeOrder.setDeliveryTime(new Date());
            cakeOrder.setDeliveryUser(user.getUsername());
            this.updateById(cakeOrder);
        }
        
        List<CakeOrder> cakeOrders = this.selectAll();
        model.addAttribute("orderList",cakeOrders);
        return "manage/order-manage";
    }

    @Transactional
    public String receiveOrderDetail(String orderDetailId, Model model) {
        OrderDetail orderDetail = orderDetailMapper.selectByPrimaryKey(orderDetailId);
        
        orderDetail.setDeliveryStatus(OrderStatusEnum.RECEIVED.getValue());
        orderDetail.setUpdateDate(new Date());
        orderDetailMapper.updateByPrimaryKeySelective(orderDetail);
        
        CakeOrder cakeOrder = this.selectById(orderDetail.getOrderId());
        List<OrderDetail> allDetails = orderDetailMapper.getOrderDetailByOrderId(orderDetail.getOrderId());
        
        boolean allReceived = true;
        for (OrderDetail detail : allDetails) {
            if (!OrderStatusEnum.RECEIVED.getValue().equals(detail.getDeliveryStatus())) {
                allReceived = false;
                break;
            }
        }
        
        if (allReceived) {
            cakeOrder.setReceiveStatus(OrderStatusEnum.RECEIVED.getValue());
            cakeOrder.setUpdateTime(new Date());
            this.updateById(cakeOrder);
        }
        
        return getOrderInfos(model);
    }

    public String getOrderDetailsForManage(String orderId, Model model) {
        List<OrderDetail> orderDetails = orderDetailMapper.getOrderDetailByOrderId(orderId);
        model.addAttribute("orderDetailList", orderDetails);
        CakeOrder order = this.selectById(orderId);
        model.addAttribute("order", order);
        return "manage/order-detail-manage";
    }
}
