package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.CartBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.dto.CartDTO;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.CartDetail;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.mapper.CakeMapper;
import com.jesse.onecake.mapper.CartDetailMapper;
import com.jesse.onecake.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class ApiCartController {

    @Autowired
    private CartBiz cartBiz;

    @Autowired
    private CartDetailMapper cartDetailMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CakeMapper cakeMapper;

    @PostMapping("/add")
    public BaseResponse addCart(@RequestParam String cakeId, @RequestParam Integer quantity) {
        Object result = cartBiz.addCart(cakeId, quantity);
        return BaseResponse.succ().withData(result);
    }

    @GetMapping("/count")
    public BaseResponse cartCount() {
        Map<String, Integer> map = new HashMap<>();
        User user = userMapper.findByName(UserUtils.getUserName());
        if (user == null) {
            map.put("count", 0);
            return BaseResponse.succ().withData(map);
        }
        Integer count = cartDetailMapper.selectCountCartDetailByUserId(user.getId().toString());
        map.put("count", count != null ? count : 0);
        return BaseResponse.succ().withData(map);
    }

    @GetMapping("/detail")
    public BaseResponse getCartDetail() {
        List<CartDTO> cartDTOList = new ArrayList<>();
        List<CartDetail> cartDetails = cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        Double allPrice = 0.00;
        
        for (CartDetail detail : cartDetails) {
            Cake cake = cakeMapper.selectByPrimaryKey(detail.getCakeId());
            if (cake == null) continue;
            CartDTO dto = new CartDTO();
            BeanUtils.copyProperties(cake, dto);
            dto.setId(Integer.parseInt(cake.getId().toString()));
            dto.setQuantity(detail.getQuantity());
            dto.setTotalPrice(dto.getPrice() * dto.getQuantity());
            allPrice = dto.getPrice() * dto.getQuantity() + allPrice;
            cartDTOList.add(dto);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("cartList", cartDTOList);
        result.put("allPrice", allPrice);
        return BaseResponse.succ().withData(result);
    }

    @PostMapping("/changeQuantity")
    public BaseResponse changeCartQuantity(@RequestParam String cakeId, @RequestParam String operation) {
        List<CartDetail> cartDetails = cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if (cakeId != null && cakeId.equals(cartDetail.getCakeId())) {
                if ("increment".equals(operation)) {
                    cartDetail.setQuantity(cartDetail.getQuantity() + 1);
                } else {
                    if (cartDetail.getQuantity() == 1) {
                        cartDetail.setQuantity(1);
                    } else {
                        cartDetail.setQuantity(cartDetail.getQuantity() - 1);
                    }
                }
                cartDetailMapper.updateByPrimaryKey(cartDetail);
                break;
            }
        }
        return getCartDetail();
    }

    @DeleteMapping("/remove/{cakeId}")
    public BaseResponse removeOne(@PathVariable("cakeId") String cakeId) {
        if (cakeId == null) {
            return BaseResponse.error("删除购物车商品ID为空");
        }
        List<CartDetail> cartDetails = cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if (cakeId.equals(cartDetail.getCakeId())) {
                cartDetailMapper.deleteByPrimaryKey(cartDetail);
                break;
            }
        }
        return getCartDetail();
    }
}
