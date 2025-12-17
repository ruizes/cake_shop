package com.jesse.onecake.controller;

import com.jesse.onecake.biz.CakeBaseBiz;
import com.jesse.onecake.biz.CakeCreamBiz;
import com.jesse.onecake.biz.CakeDecorationBiz;
import com.jesse.onecake.biz.CakeDiyConfigBiz;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.dto.CakeDiyDTO;
import com.jesse.onecake.dto.CakeDiyPreviewDTO;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.entity.CakeCream;
import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.entity.CakeDiyConfig;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(value = "diy")
public class CakeDiyController {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;

    @Autowired
    private CakeCreamBiz cakeCreamBiz;

    @Autowired
    private CakeDecorationBiz cakeDecorationBiz;

    @Autowired
    private CakeDiyConfigBiz cakeDiyConfigBiz;

    /**
     * 打开DIY蛋糕页面（根路径）
     */
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String diyPage(Model model) {
        // 获取可用的胚体、奶油和装饰
        List<CakeBase> bases = cakeBaseBiz.getAvailableBases();
        List<CakeCream> creams = cakeCreamBiz.getAvailableCreams();
        List<CakeDecoration> decorations = cakeDecorationBiz.getAvailableDecorations();

        model.addAttribute("bases", bases);
        model.addAttribute("creams", creams);
        model.addAttribute("decorations", decorations);

        return "diy/cake_diy";
    }

    /**
     * 打开DIY蛋糕页面（兼容旧路径）
     */
    @RequestMapping(value = "/page", method = RequestMethod.GET)
    public String diyPageAlias(Model model) {
        return diyPage(model);
    }

    /**
     * 获取所有可用的胚体
     */
    @ApiOperation("获取所有可用的蛋糕胚体")
    @RequestMapping(value = "/bases", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<List<CakeBase>> getAvailableBases() {
        List<CakeBase> bases = cakeBaseBiz.getAvailableBases();
        return new BaseResponse<List<CakeBase>>().withData(bases);
    }

    /**
     * 获取所有可用的奶油
     */
    @ApiOperation("获取所有可用的奶油")
    @RequestMapping(value = "/creams", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<List<CakeCream>> getAvailableCreams() {
        List<CakeCream> creams = cakeCreamBiz.getAvailableCreams();
        return new BaseResponse<List<CakeCream>>().withData(creams);
    }

    /**
     * 获取所有可用的装饰
     */
    @ApiOperation("获取所有可用的装饰")
    @RequestMapping(value = "/decorations", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<List<CakeDecoration>> getAvailableDecorations() {
        List<CakeDecoration> decorations = cakeDecorationBiz.getAvailableDecorations();
        return new BaseResponse<List<CakeDecoration>>().withData(decorations);
    }

    /**
     * 根据类型获取装饰
     */
    @ApiOperation("根据类型获取装饰")
    @ApiImplicitParam(name = "type", value = "装饰类型", required = true, dataType = "String")
    @RequestMapping(value = "/decorations/type/{type}", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<List<CakeDecoration>> getDecorationsByType(@PathVariable String type) {
        List<CakeDecoration> decorations = cakeDecorationBiz.getDecorationsByType(type);
        return new BaseResponse<List<CakeDecoration>>().withData(decorations);
    }

    /**
     * 实时计算价格
     */
    @ApiOperation("实时计算DIY蛋糕价格")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "baseId", value = "胚体ID", required = true, dataType = "String"),
            @ApiImplicitParam(name = "creamId", value = "奶油ID", required = true, dataType = "String")
    })
    @RequestMapping(value = "/calculate-price", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse<Double> calculatePrice(@RequestBody CakeDiyDTO diyDTO) {
        double totalPrice = cakeDiyConfigBiz.calculateTotalPrice(
                diyDTO.getBaseId(), 
                diyDTO.getCreamId(), 
                diyDTO.getDecorations()
        );
        return new BaseResponse<Double>().withData(totalPrice);
    }

    /**
     * 创建DIY蛋糕配置
     */
    @ApiOperation("创建DIY蛋糕配置")
    @ApiImplicitParam(name = "diyDTO", value = "DIY蛋糕配置信息", required = true, dataType = "CakeDiyDTO")
    @RequestMapping(value = "/config", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse<CakeDiyConfig> createDiyConfig(@RequestBody CakeDiyDTO diyDTO) {
        CakeDiyConfig diyConfig = cakeDiyConfigBiz.createDiyConfig(diyDTO);
        return new BaseResponse<CakeDiyConfig>().withData(diyConfig);
    }

    /**
     * 更新DIY蛋糕配置
     */
    @ApiOperation("更新DIY蛋糕配置")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "DIY配置ID", required = true, dataType = "String"),
            @ApiImplicitParam(name = "diyDTO", value = "DIY蛋糕配置信息", required = true, dataType = "CakeDiyDTO")
    })
    @RequestMapping(value = "/config/{id}", method = RequestMethod.PUT)
    @ResponseBody
    public BaseResponse<CakeDiyConfig> updateDiyConfig(@PathVariable String id, @RequestBody CakeDiyDTO diyDTO) {
        CakeDiyConfig diyConfig = cakeDiyConfigBiz.updateDiyConfig(id, diyDTO);
        return new BaseResponse<CakeDiyConfig>().withData(diyConfig);
    }

    /**
     * 获取DIY蛋糕预览信息
     */
    @ApiOperation("获取DIY蛋糕预览信息")
    @ApiImplicitParam(name = "id", value = "DIY配置ID", required = true, dataType = "String")
    @RequestMapping(value = "/config/{id}/preview", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<CakeDiyPreviewDTO> getDiyPreview(@PathVariable String id) {
        CakeDiyPreviewDTO previewDTO = cakeDiyConfigBiz.getDiyPreview(id);
        return new BaseResponse<CakeDiyPreviewDTO>().withData(previewDTO);
    }

    /**
     * 获取DIY蛋糕配置详情
     */
    @ApiOperation("获取DIY蛋糕配置详情")
    @ApiImplicitParam(name = "id", value = "DIY配置ID", required = true, dataType = "String")
    @RequestMapping(value = "/config/{id}", method = RequestMethod.GET)
    @ResponseBody
    public BaseResponse<CakeDiyConfig> getDiyConfigById(@PathVariable String id) {
        CakeDiyConfig diyConfig = cakeDiyConfigBiz.getDiyConfigById(id);
        return new BaseResponse<CakeDiyConfig>().withData(diyConfig);
    }
}
