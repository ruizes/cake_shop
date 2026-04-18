package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.dto.CartDTO;
import com.jesse.onecake.entity.*;
import com.jesse.onecake.mapper.*;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import java.util.*;

@Service
public class CartBiz extends BaseBiz<CartMapper, Cart> {
    @Autowired private UserMapper userMapper;
    @Autowired private CartDetailMapper cartDetailMapper;
    @Autowired private IdService idService;
    @Autowired private CakeMapper cakeMapper;
    @Autowired private DiyCakeBiz diyCakeBiz;

    @Transactional
    public Object addCart(String cakeId, Integer quantity) {
        String userName = UserUtils.getUserName();
        User user = userMapper.findByName(userName);
        Cart cart = this.mapper.findCartByUserId(user.getId().toString());
        if (cart != null) {
            List<CartDetail>  cartDetail = cartDetailMapper.selectCartDetailByUserId(user.getId().toString());
            boolean alreadyExist = false;
            for (CartDetail detail : cartDetail) {
                if (detail.getCakeId() != null && cakeId.equals(detail.getCakeId())) {
                    detail.setQuantity(detail.getQuantity() + quantity);
                    detail.setUpdateDate(new Date());
                    alreadyExist = true;
                    try{
                        cartDetailMapper.updateByPrimaryKeySelective(detail);
                    }catch (RuntimeException e){
                        throw new RuntimeException(e);
                    }
                    break;
                }
            }
            if (!alreadyExist) {
                CartDetail extenalDetail = new CartDetail();
                extenalDetail.setCakeId(cakeId);
                extenalDetail.setQuantity(quantity);
                extenalDetail.setCartId(cart.getId().toString());
                extenalDetail.setId(idService.genId());
                extenalDetail.setCreateDate(new Date());
                extenalDetail.setIsDiy(false);
                try{
                    cartDetailMapper.insertSelective(extenalDetail);
                }catch (RuntimeException e){
                    throw new RuntimeException(e);
                }
            }
        } else {
            Cart externalCart = new Cart();
            externalCart.setId(idService.genId());
            externalCart.setUserId(user.getId().toString());
            externalCart.setCreateDate(new Date());
            externalCart.setCreateUser(userName);
            CartDetail externalDetail = new CartDetail();
            externalDetail.setId(idService.genId());
            externalDetail.setCartId(externalCart.getId().toString());
            externalDetail.setCakeId(cakeId);
            externalDetail.setQuantity(quantity);
            externalDetail.setCreateDate(new Date());
            externalDetail.setIsDiy(false);
            try{
                this.mapper.insertSelective(externalCart);
                cartDetailMapper.insertSelective(externalDetail);
            }catch (RuntimeException e){
                throw new RuntimeException(e);
            }
        }
        Integer count = cartDetailMapper.selectCountCartDetailByUserId(user.getId().toString());
        Map<String,Integer> map = new HashMap<>();
        map.put("count",count);
        return map;
    }

    @Transactional
    public Object addDiyCakeToCart(String diyCakeId, Integer quantity) {
        String userName = UserUtils.getUserName();
        User user = userMapper.findByName(userName);
        
        DiyCake diyCake = diyCakeBiz.selectById(diyCakeId);
        if (diyCake == null) {
            throw new RuntimeException("DIY蛋糕不存在");
        }
        
        Cart cart = this.mapper.findCartByUserId(user.getId().toString());
        if (cart != null) {
            CartDetail extenalDetail = new CartDetail();
            extenalDetail.setDiyCakeId(diyCakeId);
            extenalDetail.setIsDiy(true);
            extenalDetail.setQuantity(quantity);
            extenalDetail.setCartId(cart.getId().toString());
            extenalDetail.setId(idService.genId());
            extenalDetail.setCreateDate(new Date());
            try{
                cartDetailMapper.insertSelective(extenalDetail);
            }catch (RuntimeException e){
                throw new RuntimeException(e);
            }
        } else {
            Cart externalCart = new Cart();
            externalCart.setId(idService.genId());
            externalCart.setUserId(user.getId().toString());
            externalCart.setCreateDate(new Date());
            externalCart.setCreateUser(userName);
            
            CartDetail externalDetail = new CartDetail();
            externalDetail.setId(idService.genId());
            externalDetail.setCartId(externalCart.getId().toString());
            externalDetail.setDiyCakeId(diyCakeId);
            externalDetail.setIsDiy(true);
            externalDetail.setQuantity(quantity);
            externalDetail.setCreateDate(new Date());
            
            try{
                this.mapper.insertSelective(externalCart);
                cartDetailMapper.insertSelective(externalDetail);
            }catch (RuntimeException e){
                throw new RuntimeException(e);
            }
        }
        
        Integer count = cartDetailMapper.selectCountCartDetailByUserId(user.getId().toString());
        Map<String,Object> map = new HashMap<>();
        map.put("count",count);
        map.put("success",true);
        map.put("diyCakeId",diyCakeId);
        return map;
    }

    public String getCartDetail(Model model,boolean isAjax) {
        User user = userMapper.findByName(UserUtils.getUserName());
        List<CartDTO> cartDTOList = new ArrayList<>();
        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        Double allPrice = 0.00;
        
        for (CartDetail detail : cartDetails) {
            CartDTO dto = new CartDTO();
            dto.setCartDetailId(detail.getId().toString());
            
            if (detail.getIsDiy() != null && detail.getIsDiy()) {
                DiyCake diyCake = diyCakeBiz.getDiyCakeWithDetails(detail.getDiyCakeId());
                if (diyCake != null) {
                    dto.setIsDiy(true);
                    dto.setDiyCakeId(diyCake.getId().toString());
                    dto.setName(diyCake.getName() != null ? diyCake.getName() : "DIY定制蛋糕");
                    dto.setPrice(diyCake.getTotalPrice());
                    dto.setImg(diyCake.getPreviewImg());
                    dto.setDiyCakeDetail(diyCakeBiz.getDiyCakeJson(diyCake));
                }
            } else {
                if (detail.getCakeId() != null) {
                    Cake cake = this.cakeMapper.selectByPrimaryKey(detail.getCakeId());
                    if (cake != null) {
                        BeanUtils.copyProperties(cake, dto);
                        dto.setId(Integer.parseInt(cake.getId().toString()));
                        dto.setIsDiy(false);
                    }
                }
            }
            
            dto.setQuantity(detail.getQuantity());
            if (dto.getPrice() != null) {
                dto.setTotalPrice(dto.getPrice() * dto.getQuantity());
                allPrice = dto.getPrice() * dto.getQuantity() + allPrice;
            }
            cartDTOList.add(dto);
        }
        
        model.addAttribute("cartList",cartDTOList);
        model.addAttribute("allPrice",allPrice);
        model.addAttribute("currentUser",user);
        if(isAjax){
            return "checkout::cartDetailList";
        } else {
            return "checkout";
        }
    }

    public String changeCartQuantity(String cakeId, String operation, Model model) {
        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if (cakeId != null && cakeId.equals(cartDetail.getCakeId())) {
                if("increment".equals(operation)) {
                    cartDetail.setQuantity(cartDetail.getQuantity() + 1);
                } else {
                    if (cartDetail.getQuantity() == 1) {
                        cartDetail.setQuantity(1);
                    } else {
                        cartDetail.setQuantity(cartDetail.getQuantity() - 1);
                    }
                }
                this.cartDetailMapper.updateByPrimaryKey(cartDetail);
            }
        }
        return this.getCartDetail(model,true);
    }

    public String changeDiyCartQuantity(String cartDetailId, String operation, Model model) {
        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if (cartDetailId != null && cartDetailId.equals(cartDetail.getId().toString())) {
                if("increment".equals(operation)) {
                    cartDetail.setQuantity(cartDetail.getQuantity() + 1);
                } else {
                    if (cartDetail.getQuantity() == 1) {
                        cartDetail.setQuantity(1);
                    } else {
                        cartDetail.setQuantity(cartDetail.getQuantity() - 1);
                    }
                }
                cartDetail.setUpdateDate(new Date());
                this.cartDetailMapper.updateByPrimaryKey(cartDetail);
            }
        }
        return this.getCartDetail(model,true);
    }

    public String removeOne(String cakeId,Model model) {
        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if(cakeId.equals(cartDetail.getCakeId())) {
                this.cartDetailMapper.deleteByPrimaryKey(cartDetail);
                break;
            }
        }
        return this.getCartDetail(model,false);
    }

    public String removeDiyCake(String cartDetailId, Model model) {
        List<CartDetail> cartDetails = this.cartDetailMapper.selectCartDetailByUserName(UserUtils.getUserName());
        for (CartDetail cartDetail : cartDetails) {
            if(cartDetailId.equals(cartDetail.getId().toString())) {
                this.cartDetailMapper.deleteByPrimaryKey(cartDetail);
                break;
            }
        }
        return this.getCartDetail(model,false);
    }
}
