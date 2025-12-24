package com.jesse.onecake.controller;

import com.jesse.onecake.biz.CakeDiyBiz;
import com.jesse.onecake.entity.CakeDiy;
import com.jesse.onecake.entity.CakeDiyBase;
import com.jesse.onecake.entity.CakeDiyCream;
import com.jesse.onecake.entity.CakeDiyDecoration;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping(value = "cake/diy")
public class CakeDiyController {

    @Autowired
    private CakeDiyBiz cakeDiyBiz;

    @Autowired
    private IdService idService;

    // 显示DIY蛋糕界面
    @RequestMapping("/index")
    public String diyIndex(Model model) {
        // 获取所有可用的胚体、奶油和装饰
        List<CakeDiyBase> bases = cakeDiyBiz.getAvailableBases();
        List<CakeDiyCream> creams = cakeDiyBiz.getAvailableCreams();
        List<CakeDiyDecoration> decorations = cakeDiyBiz.getAvailableDecorations();

        model.addAttribute("bases", bases);
        model.addAttribute("creams", creams);
        model.addAttribute("decorations", decorations);

        return "diy-cake";
    }

    // 计算DIY蛋糕的总价
    @RequestMapping(value = "/calculate", method = RequestMethod.POST)
    @ResponseBody
    public BigDecimal calculatePrice(@RequestParam String baseId, @RequestParam String creamId, @RequestParam(required = false) List<String> decorationIds) {
        return cakeDiyBiz.calculateTotalPrice(baseId, creamId, decorationIds);
    }

    // 保存DIY蛋糕组合
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    @ResponseBody
    public String saveDiyCake(@RequestParam String baseId, @RequestParam String creamId, @RequestParam(required = false) List<String> decorationIds) {
        // 计算总价
        BigDecimal totalPrice = cakeDiyBiz.calculateTotalPrice(baseId, creamId, decorationIds);

        // 创建DIY蛋糕组合
        CakeDiy cakeDiy = new CakeDiy();
        cakeDiy.setId(idService.genId());
        cakeDiy.setBaseId(baseId);
        cakeDiy.setCreamId(creamId);
        cakeDiy.setDecorations(decorationIds != null ? String.join(",", decorationIds) : null);
        cakeDiy.setTotalPrice(totalPrice);

        // 保存到数据库
        cakeDiyBiz.saveCakeDiy(cakeDiy);

        return cakeDiy.getId();
    }

    // 根据ID获取DIY蛋糕组合
    @RequestMapping(value = "/get/{id}", method = RequestMethod.GET)
    @ResponseBody
    public CakeDiy getDiyCake(@PathVariable String id) {
        return cakeDiyBiz.getCakeDiyById(id);
    }
}
