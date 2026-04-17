package com.jesse.onecake.biz;

import com.alibaba.fastjson.JSON;
import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.*;
import com.jesse.onecake.mapper.DiyCakeMapper;
import com.jesse.onecake.mapper.UserMapper;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

@Service
public class DiyCakeBiz extends BaseBiz<DiyCakeMapper, DiyCake> {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;
    @Autowired
    private CakeStyleBiz cakeStyleBiz;
    @Autowired
    private CakePatternBiz cakePatternBiz;
    @Autowired
    private CakeDecorationBiz cakeDecorationBiz;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private IdService idService;

    public Double calculateTotalPrice(String cakeBaseId, String cakeStyleId, 
                                        String cakePatternId, List<String> decorationIds) {
        Double totalPrice = 0.0;

        if (cakeBaseId != null && !cakeBaseId.isEmpty()) {
            CakeBase cakeBase = cakeBaseBiz.selectById(cakeBaseId);
            if (cakeBase != null && cakeBase.getPrice() != null) {
                totalPrice += cakeBase.getPrice();
            }
        }

        if (cakeStyleId != null && !cakeStyleId.isEmpty()) {
            CakeStyle cakeStyle = cakeStyleBiz.selectById(cakeStyleId);
            if (cakeStyle != null && cakeStyle.getPrice() != null) {
                totalPrice += cakeStyle.getPrice();
            }
        }

        if (cakePatternId != null && !cakePatternId.isEmpty()) {
            CakePattern cakePattern = cakePatternBiz.selectById(cakePatternId);
            if (cakePattern != null && cakePattern.getPrice() != null) {
                totalPrice += cakePattern.getPrice();
            }
        }

        if (decorationIds != null && !decorationIds.isEmpty()) {
            List<CakeDecoration> decorations = cakeDecorationBiz.findByIds(decorationIds);
            for (CakeDecoration decoration : decorations) {
                if (decoration.getPrice() != null) {
                    totalPrice += decoration.getPrice();
                }
            }
        }

        return totalPrice;
    }

    @Transactional
    public DiyCake saveDiyCake(DiyCake diyCake) {
        String userName = UserUtils.getUserName();
        User user = userMapper.findByName(userName);
        
        if (diyCake.getId() == null || diyCake.getId().toString().isEmpty()) {
            diyCake.setId(idService.genId());
            diyCake.setCreateDate(new Date());
        }
        
        if (user != null) {
            diyCake.setUserId(user.getId().toString());
        }
        
        Double totalPrice = calculateTotalPrice(
            diyCake.getCakeBaseId(),
            diyCake.getCakeStyleId(),
            diyCake.getCakePatternId(),
            diyCake.getDecorationIds() != null ? 
                Arrays.asList(diyCake.getDecorationIds().split(",")) : null
        );
        diyCake.setTotalPrice(totalPrice);
        diyCake.setUpdateDate(new Date());
        diyCake.setStatus("active");

        if (diyCake.getId() != null && this.selectById(diyCake.getId()) != null) {
            this.updateSelectiveById(diyCake);
        } else {
            this.insertSelective(diyCake);
        }

        return diyCake;
    }

    public DiyCake getDiyCakeWithDetails(Object id) {
        DiyCake diyCake = this.selectById(id);
        if (diyCake != null) {
            if (diyCake.getCakeBaseId() != null) {
                diyCake.setCakeBase(cakeBaseBiz.selectById(diyCake.getCakeBaseId()));
            }
            if (diyCake.getCakeStyleId() != null) {
                diyCake.setCakeStyle(cakeStyleBiz.selectById(diyCake.getCakeStyleId()));
            }
            if (diyCake.getCakePatternId() != null) {
                diyCake.setCakePattern(cakePatternBiz.selectById(diyCake.getCakePatternId()));
            }
            if (diyCake.getDecorationIds() != null && !diyCake.getDecorationIds().isEmpty()) {
                diyCake.setDecorations(cakeDecorationBiz.findByIdsString(diyCake.getDecorationIds()));
            }
        }
        return diyCake;
    }

    public String loadDiyPage(Model model) {
        model.addAttribute("cakeBases", cakeBaseBiz.findAllActive());
        model.addAttribute("cakeStyles", cakeStyleBiz.findAllActive());
        model.addAttribute("cakePatterns", cakePatternBiz.findAllActive());
        model.addAttribute("cakeDecorations", cakeDecorationBiz.findAllActive());
        
        model.addAttribute("baseFlavors", cakeBaseBiz.findAllFlavors());
        model.addAttribute("styleCategories", cakeStyleBiz.findAllCategories());
        model.addAttribute("patternCategories", cakePatternBiz.findAllCategories());
        model.addAttribute("decorationCategories", cakeDecorationBiz.findAllCategories());

        return "diy-cake";
    }

    public Map<String, Object> calculatePrice(String cakeBaseId, String cakeStyleId, 
                                                  String cakePatternId, String decorationIds) {
        List<String> decIds = null;
        if (decorationIds != null && !decorationIds.isEmpty()) {
            decIds = Arrays.asList(decorationIds.split(","));
        }
        
        Double totalPrice = calculateTotalPrice(cakeBaseId, cakeStyleId, cakePatternId, decIds);
        
        Map<String, Object> result = new HashMap<>();
        result.put("totalPrice", totalPrice);
        result.put("success", true);
        
        return result;
    }

    public String getDiyCakeJson(DiyCake diyCake) {
        DiyCake detailDiyCake = getDiyCakeWithDetails(diyCake.getId());
        Map<String, Object> jsonMap = new HashMap<>();
        jsonMap.put("id", detailDiyCake.getId());
        jsonMap.put("name", detailDiyCake.getName());
        jsonMap.put("totalPrice", detailDiyCake.getTotalPrice());
        jsonMap.put("customText", detailDiyCake.getCustomText());
        jsonMap.put("specialRequest", detailDiyCake.getSpecialRequest());
        
        if (detailDiyCake.getCakeBase() != null) {
            Map<String, Object> baseMap = new HashMap<>();
            baseMap.put("id", detailDiyCake.getCakeBase().getId());
            baseMap.put("name", detailDiyCake.getCakeBase().getName());
            baseMap.put("flavor", detailDiyCake.getCakeBase().getFlavor());
            baseMap.put("size", detailDiyCake.getCakeBase().getSize());
            baseMap.put("price", detailDiyCake.getCakeBase().getPrice());
            jsonMap.put("cakeBase", baseMap);
        }
        
        if (detailDiyCake.getCakeStyle() != null) {
            Map<String, Object> styleMap = new HashMap<>();
            styleMap.put("id", detailDiyCake.getCakeStyle().getId());
            styleMap.put("name", detailDiyCake.getCakeStyle().getName());
            styleMap.put("price", detailDiyCake.getCakeStyle().getPrice());
            jsonMap.put("cakeStyle", styleMap);
        }
        
        if (detailDiyCake.getCakePattern() != null) {
            Map<String, Object> patternMap = new HashMap<>();
            patternMap.put("id", detailDiyCake.getCakePattern().getId());
            patternMap.put("name", detailDiyCake.getCakePattern().getName());
            patternMap.put("price", detailDiyCake.getCakePattern().getPrice());
            jsonMap.put("cakePattern", patternMap);
        }
        
        if (detailDiyCake.getDecorations() != null && !detailDiyCake.getDecorations().isEmpty()) {
            List<Map<String, Object>> decList = new ArrayList<>();
            for (CakeDecoration dec : detailDiyCake.getDecorations()) {
                Map<String, Object> decMap = new HashMap<>();
                decMap.put("id", dec.getId());
                decMap.put("name", dec.getName());
                decMap.put("category", dec.getCategory());
                decMap.put("price", dec.getPrice());
                decList.add(decMap);
            }
            jsonMap.put("decorations", decList);
        }
        
        return JSON.toJSONString(jsonMap);
    }
}
