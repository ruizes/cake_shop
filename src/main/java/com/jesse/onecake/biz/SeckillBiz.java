package com.jesse.onecake.biz;

import com.alibaba.fastjson.JSON;
import com.jesse.onecake.common.config.redis.RedisService;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.SeckillCake;
import com.jesse.onecake.entity.SeckillOrder;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.enums.OrderStatusEnum;
import com.jesse.onecake.mapper.CakeMapper;
import com.jesse.onecake.mapper.SeckillCakeMapper;
import com.jesse.onecake.mapper.SeckillOrderMapper;
import com.jesse.onecake.mapper.UserMapper;
import com.lxm.idgenerator.service.intf.IdService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class SeckillBiz {

    private static final Logger logger = LoggerFactory.getLogger(SeckillBiz.class);

    private static final String SECKILL_STOCK_PREFIX = "seckill:stock:";
    private static final String SECKILL_CAKE_PREFIX = "seckill:cake:";
    private static final String SECKILL_USER_PREFIX = "seckill:user:";
    private static final String SECKILL_END_FLAG = "seckill:end:";

    @Autowired
    private SeckillCakeMapper seckillCakeMapper;

    @Autowired
    private SeckillOrderMapper seckillOrderMapper;

    @Autowired
    private CakeMapper cakeMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisService redisService;

    @Autowired
    private IdService idService;

    private DefaultRedisScript<Long> stockScript;

    @PostConstruct
    public void init() {
        stockScript = new DefaultRedisScript<>();
        stockScript.setScriptText(
                "local stock = redis.call('get', KEYS[1]) " +
                "if stock == false then " +
                "    return -1 " +
                "end " +
                "if tonumber(stock) <= 0 then " +
                "    return 0 " +
                "end " +
                "return redis.call('decr', KEYS[1])"
        );
        stockScript.setResultType(Long.class);
    }

    public void preheatSeckillToRedis() {
        Date now = new Date();
        List<SeckillCake> seckillCakes = seckillCakeMapper.selectAll();
        
        for (SeckillCake seckillCake : seckillCakes) {
            if ("ACTIVE".equals(seckillCake.getStatus()) && 
                now.after(seckillCake.getStartTime()) && 
                now.before(seckillCake.getEndTime())) {
                
                String stockKey = SECKILL_STOCK_PREFIX + seckillCake.getId();
                String cakeKey = SECKILL_CAKE_PREFIX + seckillCake.getId();
                String endFlagKey = SECKILL_END_FLAG + seckillCake.getId();
                
                redisService.set(stockKey, seckillCake.getStockCount());
                redisService.set(cakeKey, JSON.toJSONString(seckillCake));
                redisService.delete(endFlagKey);
                
                logger.info("秒杀活动已预热到Redis: cakeId={}, cakeName={}, stock={}", 
                    seckillCake.getId(), seckillCake.getCakeName(), seckillCake.getStockCount());
            }
        }
    }

    public SeckillCake getSeckillCakeById(String seckillCakeId) {
        String cakeKey = SECKILL_CAKE_PREFIX + seckillCakeId;
        Object cakeObj = redisService.get(cakeKey);
        
        if (cakeObj != null) {
            return JSON.parseObject(cakeObj.toString(), SeckillCake.class);
        }
        
        SeckillCake seckillCake = seckillCakeMapper.selectById(seckillCakeId);
        if (seckillCake != null) {
            redisService.set(cakeKey, JSON.toJSONString(seckillCake));
        }
        return seckillCake;
    }

    public int getStockFromCache(String seckillCakeId) {
        String stockKey = SECKILL_STOCK_PREFIX + seckillCakeId;
        Object stock = redisService.get(stockKey);
        if (stock == null) {
            return -1;
        }
        return Integer.parseInt(stock.toString());
    }

    @Transactional
    public Map<String, Object> doSeckill(String seckillCakeId) {
        Map<String, Object> result = new HashMap<>();
        String username = UserUtils.getUserName();
        User user = userMapper.findByName(username);
        
        if (user == null) {
            result.put("success", false);
            result.put("message", "请先登录");
            return result;
        }

        String userId = user.getId().toString();
        
        String endFlagKey = SECKILL_END_FLAG + seckillCakeId;
        if (redisService.hasKey(endFlagKey)) {
            result.put("success", false);
            result.put("message", "秒杀已结束");
            return result;
        }

        String userKey = SECKILL_USER_PREFIX + seckillCakeId + ":" + userId;
        if (redisService.hasKey(userKey)) {
            result.put("success", false);
            result.put("message", "您已抢购过该商品");
            return result;
        }

        SeckillCake seckillCake = getSeckillCakeById(seckillCakeId);
        if (seckillCake == null) {
            result.put("success", false);
            result.put("message", "秒杀活动不存在");
            return result;
        }

        Date now = new Date();
        if (now.before(seckillCake.getStartTime())) {
            result.put("success", false);
            result.put("message", "秒杀还未开始");
            return result;
        }
        if (now.after(seckillCake.getEndTime())) {
            result.put("success", false);
            result.put("message", "秒杀已结束");
            return result;
        }

        String stockKey = SECKILL_STOCK_PREFIX + seckillCakeId;
        
        Long resultStock = redisService.getStringRedisTemplate().execute(
            stockScript,
            Collections.singletonList(stockKey)
        );

        if (resultStock == null || resultStock < 0) {
            redisService.set(endFlagKey, "1");
            result.put("success", false);
            result.put("message", "秒杀已结束，库存不足");
            return result;
        }

        if (resultStock < 0) {
            redisService.set(endFlagKey, "1");
            result.put("success", false);
            result.put("message", "秒杀已结束，库存不足");
            return result;
        }

        try {
            boolean isCreated = createSeckillOrder(seckillCake, user);
            if (isCreated) {
                redisService.set(userKey, "1", 24, TimeUnit.HOURS);
                result.put("success", true);
                result.put("message", "恭喜您，秒杀成功！");
                result.put("seckillCakeId", seckillCakeId);
                result.put("userId", userId);
                logger.info("秒杀成功: userId={}, seckillCakeId={}", userId, seckillCakeId);
            } else {
                redisService.incr(stockKey, 1);
                result.put("success", false);
                result.put("message", "您已抢购过该商品");
            }
        } catch (Exception e) {
            redisService.incr(stockKey, 1);
            logger.error("秒杀失败，回滚库存: userId={}, seckillCakeId={}, error={}", 
                userId, seckillCakeId, e.getMessage());
            result.put("success", false);
            result.put("message", "秒杀失败，请稍后重试");
        }

        return result;
    }

    @Transactional
    public boolean createSeckillOrder(SeckillCake seckillCake, User user) {
        int existingCount = seckillOrderMapper.countBySeckillCakeIdAndUserId(
            seckillCake.getId(), user.getId().toString());
        if (existingCount > 0) {
            return false;
        }

        int updateCount = seckillCakeMapper.decreaseStock(seckillCake.getId());
        if (updateCount <= 0) {
            throw new RuntimeException("库存不足");
        }

        SeckillOrder seckillOrder = new SeckillOrder();
        seckillOrder.setId(idService.genId());
        seckillOrder.setSeckillCakeId(seckillCake.getId());
        seckillOrder.setUserId(user.getId().toString());
        seckillOrder.setUserName(user.getUsername());
        seckillOrder.setCakeId(seckillCake.getCakeId());
        seckillOrder.setCakeName(seckillCake.getCakeName());
        seckillOrder.setPrice(seckillCake.getSeckillPrice());
        seckillOrder.setQuantity(1);
        seckillOrder.setAddress(user.getAddress());
        seckillOrder.setStatus(OrderStatusEnum.TO_BE_PAID.getValue());
        seckillOrder.setCreateTime(new Date());
        
        seckillOrderMapper.insertSelective(seckillOrder);
        
        logger.info("秒杀订单创建成功: orderId={}, userId={}, seckillCakeId={}", 
            seckillOrder.getId(), user.getId(), seckillCake.getId());
        
        return true;
    }

    public String getSeckillPage(String seckillCakeId, Model model) {
        SeckillCake seckillCake = getSeckillCakeById(seckillCakeId);
        
        if (seckillCake == null) {
            model.addAttribute("message", "秒杀活动不存在");
            return "error";
        }

        Cake cake = cakeMapper.selectByPrimaryKey(seckillCake.getCakeId());
        seckillCake.setCake(cake);

        int stock = getStockFromCache(seckillCakeId);
        
        model.addAttribute("seckillCake", seckillCake);
        model.addAttribute("stock", stock);
        model.addAttribute("currentTime", System.currentTimeMillis());
        model.addAttribute("startTime", seckillCake.getStartTime().getTime());
        model.addAttribute("endTime", seckillCake.getEndTime().getTime());

        return "seckill";
    }

    public String listActiveSeckills(Model model) {
        List<SeckillCake> allSeckills = seckillCakeMapper.selectAll();
        List<SeckillCake> activeSeckills = new ArrayList<>();
        Date now = new Date();
        
        for (SeckillCake seckillCake : allSeckills) {
            if ("ACTIVE".equals(seckillCake.getStatus()) && 
                now.after(seckillCake.getStartTime()) && 
                now.before(seckillCake.getEndTime())) {
                
                int stock = getStockFromCache(seckillCake.getId());
                if (stock > 0) {
                    activeSeckills.add(seckillCake);
                }
            }
        }
        
        model.addAttribute("activeSeckills", activeSeckills);
        return "seckill-list";
    }

    @Transactional
    public String paySeckillOrder(String seckillOrderId, Model model) {
        SeckillOrder seckillOrder = seckillOrderMapper.selectByPrimaryKey(seckillOrderId);
        
        if (seckillOrder == null) {
            model.addAttribute("message", "订单不存在");
            return "error";
        }

        String username = UserUtils.getUserName();
        User user = userMapper.findByName(username);
        
        if (!seckillOrder.getUserId().equals(user.getId().toString())) {
            model.addAttribute("message", "无权操作此订单");
            return "error";
        }

        if (!OrderStatusEnum.TO_BE_PAID.getValue().equals(seckillOrder.getStatus())) {
            model.addAttribute("message", "订单状态异常");
            return "error";
        }

        seckillOrder.setStatus(OrderStatusEnum.PAID.getValue());
        seckillOrder.setPayTime(new Date());
        seckillOrderMapper.updateByPrimaryKey(seckillOrder);

        model.addAttribute("order", seckillOrder);
        model.addAttribute("message", "支付成功！");
        
        return "seckill-order-success";
    }

    public String getUserSeckillOrders(Model model) {
        String username = UserUtils.getUserName();
        User user = userMapper.findByName(username);
        
        List<SeckillOrder> orders = new ArrayList<>();
        List<SeckillOrder> allOrders = seckillOrderMapper.selectAll();
        
        for (SeckillOrder order : allOrders) {
            if (order.getUserId().equals(user.getId().toString())) {
                orders.add(order);
            }
        }
        
        model.addAttribute("seckillOrders", orders);
        return "user/seckill-order";
    }
}
