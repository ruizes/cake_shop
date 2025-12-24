package com.jesse.onecake.controller;

import com.jesse.onecake.biz.CakeBaseBiz;
import com.jesse.onecake.biz.CreamBiz;
import com.jesse.onecake.biz.DecorationBiz;
import com.jesse.onecake.biz.DiyCakeBiz;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.entity.Cream;
import com.jesse.onecake.entity.Decoration;
import com.jesse.onecake.entity.DiyCake;
import com.jesse.onecake.enums.CakeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping(value = "diy")
public class DiyCakeController {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;

    @Autowired
    private CreamBiz creamBiz;

    @Autowired
    private DecorationBiz decorationBiz;

    @Autowired
    private DiyCakeBiz diyCakeBiz;

    @RequestMapping("/")
    public String diyIndex(Model model) {
        // 获取所有可用的蛋糕胚体
        model.addAttribute("cakeBases", cakeBaseBiz.selectAll());
        // 获取所有可用的奶油
        model.addAttribute("creams", creamBiz.selectAll());
        // 获取所有可用的装饰
        model.addAttribute("decorations", decorationBiz.selectAll());
        return "diy";
    }

    @RequestMapping(value = "/cakeBases", method = RequestMethod.GET)
    @ResponseBody
    public List<CakeBase> getCakeBases() {
        return cakeBaseBiz.selectAll();
    }

    @RequestMapping(value = "/creams", method = RequestMethod.GET)
    @ResponseBody
    public List<Cream> getCreams() {
        return creamBiz.selectAll();
    }

    @RequestMapping(value = "/decorations", method = RequestMethod.GET)
    @ResponseBody
    public List<Decoration> getDecorations() {
        return decorationBiz.selectAll();
    }

    @RequestMapping(value = "/calculatePrice", method = RequestMethod.POST)
    @ResponseBody
    public Double calculatePrice(@RequestParam String cakeBaseId, @RequestParam String creamId, @RequestParam(required = false) List<String> decorationIds) {
        return diyCakeBiz.calculateTotalPrice(cakeBaseId, creamId, decorationIds);
    }

    @RequestMapping(value = "/saveDiyCake", method = RequestMethod.POST)
    @ResponseBody
    public DiyCake saveDiyCake(@RequestParam String cakeBaseId, @RequestParam String creamId, @RequestParam(required = false) List<String> decorationIds, @RequestParam(required = false) String customMessage) {
        DiyCake diyCake = new DiyCake();
        diyCake.setCakeBaseId(cakeBaseId);
        diyCake.setCreamId(creamId);
        if (decorationIds != null && !decorationIds.isEmpty()) {
            diyCake.setDecorations(String.join(",", decorationIds));
        }
        diyCake.setTotalPrice(diyCakeBiz.calculateTotalPrice(cakeBaseId, creamId, decorationIds));
        diyCake.setCustomMessage(customMessage);
        return diyCakeBiz.saveDiyCake(diyCake);
    }
}