package com.jesse.onecake.controller;

import com.jesse.onecake.biz.*;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.controller.base.BaseController;
import com.jesse.onecake.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "diy")
public class DiyCakeController extends BaseController<DiyCakeBiz, DiyCake> {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;
    @Autowired
    private CakeStyleBiz cakeStyleBiz;
    @Autowired
    private CakePatternBiz cakePatternBiz;
    @Autowired
    private CakeDecorationBiz cakeDecorationBiz;
    @Autowired
    private CartBiz cartBiz;

    @RequestMapping("")
    public String diyPage(Model model) {
        return this.biz.loadDiyPage(model);
    }

    @RequestMapping("/index")
    public String index(Model model) {
        return this.biz.loadDiyPage(model);
    }

    @RequestMapping(value = "/api/bases", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeBase> getCakeBases() {
        return cakeBaseBiz.findAllActive();
    }

    @RequestMapping(value = "/api/bases/flavor/{flavor}", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeBase> getCakeBasesByFlavor(@PathVariable String flavor) {
        return cakeBaseBiz.findByFlavor(flavor);
    }

    @RequestMapping(value = "/api/styles", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeStyle> getCakeStyles() {
        return cakeStyleBiz.findAllActive();
    }

    @RequestMapping(value = "/api/styles/category/{category}", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeStyle> getCakeStylesByCategory(@PathVariable String category) {
        return cakeStyleBiz.findByCategory(category);
    }

    @RequestMapping(value = "/api/patterns", method = RequestMethod.GET)
    @ResponseBody
    public List<CakePattern> getCakePatterns() {
        return cakePatternBiz.findAllActive();
    }

    @RequestMapping(value = "/api/patterns/category/{category}", method = RequestMethod.GET)
    @ResponseBody
    public List<CakePattern> getCakePatternsByCategory(@PathVariable String category) {
        return cakePatternBiz.findByCategory(category);
    }

    @RequestMapping(value = "/api/decorations", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeDecoration> getCakeDecorations() {
        return cakeDecorationBiz.findAllActive();
    }

    @RequestMapping(value = "/api/decorations/category/{category}", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeDecoration> getCakeDecorationsByCategory(@PathVariable String category) {
        return cakeDecorationBiz.findByCategory(category);
    }

    @RequestMapping(value = "/api/calculatePrice", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> calculatePrice(
            @RequestParam(required = false) String cakeBaseId,
            @RequestParam(required = false) String cakeStyleId,
            @RequestParam(required = false) String cakePatternId,
            @RequestParam(required = false) String decorationIds) {
        return this.biz.calculatePrice(cakeBaseId, cakeStyleId, cakePatternId, decorationIds);
    }

    @RequestMapping(value = "/api/save", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> saveDiyCake(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String cakeBaseId,
            @RequestParam(required = false) String cakeStyleId,
            @RequestParam(required = false) String cakePatternId,
            @RequestParam(required = false) String decorationIds,
            @RequestParam(required = false) String customText,
            @RequestParam(required = false) String specialRequest) {
        
        DiyCake diyCake = new DiyCake();
        if (id != null && !id.isEmpty()) {
            diyCake.setId(id);
        }
        if (name != null && !name.isEmpty()) {
            diyCake.setName(name);
        } else {
            diyCake.setName("DIY定制蛋糕");
        }
        diyCake.setCakeBaseId(cakeBaseId);
        diyCake.setCakeStyleId(cakeStyleId);
        diyCake.setCakePatternId(cakePatternId);
        diyCake.setDecorationIds(decorationIds);
        diyCake.setCustomText(customText);
        diyCake.setSpecialRequest(specialRequest);
        
        DiyCake saved = this.biz.saveDiyCake(diyCake);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("diyCakeId", saved.getId());
        result.put("totalPrice", saved.getTotalPrice());
        
        return result;
    }

    @RequestMapping(value = "/api/addToCart", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> addToCart(
            @RequestParam String diyCakeId,
            @RequestParam(defaultValue = "1") Integer quantity) {
        
        Object result = cartBiz.addDiyCakeToCart(diyCakeId, quantity);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", result);
        
        return response;
    }

    @RequestMapping(value = "/api/{id}", method = RequestMethod.GET)
    @ResponseBody
    public DiyCake getDiyCake(@PathVariable String id) {
        return this.biz.getDiyCakeWithDetails(id);
    }
}
