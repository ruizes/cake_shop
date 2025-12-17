package com.jesse.onecake.controller;

import com.jesse.onecake.biz.*;
import com.jesse.onecake.entity.*;
import com.jesse.onecake.common.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/diy")
public class DiyController {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;
    
    @Autowired
    private CakeCreamBiz cakeCreamBiz;
    
    @Autowired
    private CakeDecorationBiz cakeDecorationBiz;
    
    @Autowired
    private CakeDiyConfigBiz cakeDiyConfigBiz;
    
    @Autowired
    private CakeDiyDecorationBiz cakeDiyDecorationBiz;
    
    /**
     * 跳转到DIY蛋糕页面
     */
    @GetMapping("")
    public String diyPage(Model model) {
        return "diy";
    }
    
    /**
     * 获取所有可用的蛋糕胚体
     */
    @GetMapping("/bases")
    @ResponseBody
    public BaseResponse<List<CakeBase>> getBases() {
        try {
            List<CakeBase> bases = cakeBaseBiz.getAvailableBases();
            return BaseResponse.succ().withData(bases);
        } catch (Exception e) {
            return BaseResponse.error("获取胚体失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取所有可用的奶油
     */
    @GetMapping("/creams")
    @ResponseBody
    public BaseResponse<List<CakeCream>> getCreams() {
        try {
            List<CakeCream> creams = cakeCreamBiz.getAvailableCreams();
            return BaseResponse.succ().withData(creams);
        } catch (Exception e) {
            return BaseResponse.error("获取奶油失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取所有可用的装饰
     */
    @GetMapping("/decorations")
    @ResponseBody
    public BaseResponse<List<CakeDecoration>> getDecorations() {
        try {
            List<CakeDecoration> decorations = cakeDecorationBiz.getAvailableDecorations();
            return BaseResponse.succ().withData(decorations);
        } catch (Exception e) {
            return BaseResponse.error("获取装饰失败：" + e.getMessage());
        }
    }
    
    /**
     * 根据类型获取装饰
     */
    @GetMapping("/decorations/type/{type}")
    @ResponseBody
    public BaseResponse<List<CakeDecoration>> getDecorationsByType(@PathVariable String type) {
        try {
            List<CakeDecoration> decorations = cakeDecorationBiz.getDecorationsByType(type);
            return BaseResponse.succ().withData(decorations);
        } catch (Exception e) {
            return BaseResponse.error("获取装饰失败：" + e.getMessage());
        }
    }
    
    /**
     * 保存DIY蛋糕配置
     */
    @PostMapping("/save")
    @ResponseBody
    public BaseResponse<Void> saveDiyConfig(@RequestBody Map<String, Object> params) {
        try {
            String name = (String) params.get("name");
            String baseId = (String) params.get("baseId");
            String creamId = (String) params.get("creamId");
            List<String> decorationIds = (List<String>) params.get("decorations");
            Double totalPrice = (Double) params.get("totalPrice");
            
            // 创建DIY配置
            CakeDiyConfig diyConfig = new CakeDiyConfig();
            diyConfig.setName(name);
            diyConfig.setBaseId(baseId);
            diyConfig.setCreamId(creamId);
            diyConfig.setTotalPrice(totalPrice);
            diyConfig.setStatus("normal");
            
            cakeDiyConfigBiz.insertSelective(diyConfig);
            
            // 保存装饰关联
            if (decorationIds != null && !decorationIds.isEmpty()) {
                for (String decorationId : decorationIds) {
                    CakeDiyDecoration diyDecoration = new CakeDiyDecoration();
                    diyDecoration.setDiyConfigId(String.valueOf(diyConfig.getId()));
                    diyDecoration.setDecorationId(decorationId);
                    cakeDiyDecorationBiz.insertSelective(diyDecoration);
                }
            }
            
            return BaseResponse.succ();
        } catch (Exception e) {
            return BaseResponse.error("保存配置失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取所有可用的DIY配置
     */
    @GetMapping("/configs")
    @ResponseBody
    public BaseResponse<List<CakeDiyConfig>> getDiyConfigs() {
        try {
            List<CakeDiyConfig> configs = cakeDiyConfigBiz.getAvailableConfigs();
            return BaseResponse.succ().withData(configs);
        } catch (Exception e) {
            return BaseResponse.error("获取配置失败：" + e.getMessage());
        }
    }
    
    /**
     * 根据配置ID获取装饰
     */
    @GetMapping("/config/{configId}/decorations")
    @ResponseBody
    public BaseResponse<List<CakeDiyDecoration>> getDecorationsByConfigId(@PathVariable String configId) {
        try {
            List<CakeDiyDecoration> decorations = cakeDiyDecorationBiz.getDecorationsByDiyConfigId(configId);
            return BaseResponse.succ().withData(decorations);
        } catch (Exception e) {
            return BaseResponse.error("获取装饰失败：" + e.getMessage());
        }
    }
}