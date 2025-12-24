package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.entity.Cream;
import com.jesse.onecake.entity.Decoration;
import com.jesse.onecake.entity.DiyCake;
import com.jesse.onecake.mapper.DiyCakeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DiyCakeBiz extends BaseBiz<DiyCakeMapper, DiyCake> {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;

    @Autowired
    private CreamBiz creamBiz;

    @Autowired
    private DecorationBiz decorationBiz;

    public Double calculateTotalPrice(String cakeBaseId, String creamId, List<String> decorationIds) {
        double totalPrice = 0;

        // 计算蛋糕胚体价格
        CakeBase cakeBase = cakeBaseBiz.selectById(cakeBaseId);
        if (cakeBase != null) {
            totalPrice += cakeBase.getPrice();
        }

        // 计算奶油价格
        Cream cream = creamBiz.selectById(creamId);
        if (cream != null) {
            totalPrice += cream.getPrice();
        }

        // 计算装饰价格
        if (decorationIds != null && !decorationIds.isEmpty()) {
            for (String decorationId : decorationIds) {
                Decoration decoration = decorationBiz.selectById(decorationId);
                if (decoration != null) {
                    totalPrice += decoration.getPrice();
                }
            }
        }

        return totalPrice;
    }

    public DiyCake saveDiyCake(DiyCake diyCake) {
        diyCake.setCreateTime(new Date());
        insertSelective(diyCake);
        return diyCake;
    }
}