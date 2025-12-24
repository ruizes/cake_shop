package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDiy;
import com.jesse.onecake.entity.CakeDiyBase;
import com.jesse.onecake.entity.CakeDiyCream;
import com.jesse.onecake.entity.CakeDiyDecoration;
import com.jesse.onecake.mapper.CakeDiyBaseMapper;
import com.jesse.onecake.mapper.CakeDiyCreamMapper;
import com.jesse.onecake.mapper.CakeDiyDecorationMapper;
import com.jesse.onecake.mapper.CakeDiyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CakeDiyBiz {

    @Autowired
    private CakeDiyBaseMapper cakeDiyBaseMapper;

    @Autowired
    private CakeDiyCreamMapper cakeDiyCreamMapper;

    @Autowired
    private CakeDiyDecorationMapper cakeDiyDecorationMapper;

    @Autowired
    private CakeDiyMapper cakeDiyMapper;

    // 获取所有可用的蛋糕胚体
    public List<CakeDiyBase> getAvailableBases() {
        Example example = new Example(CakeDiyBase.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return cakeDiyBaseMapper.selectByExample(example);
    }

    // 获取所有可用的奶油
    public List<CakeDiyCream> getAvailableCreams() {
        Example example = new Example(CakeDiyCream.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return cakeDiyCreamMapper.selectByExample(example);
    }

    // 获取所有可用的装饰
    public List<CakeDiyDecoration> getAvailableDecorations() {
        Example example = new Example(CakeDiyDecoration.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return cakeDiyDecorationMapper.selectByExample(example);
    }

    // 计算DIY蛋糕的总价
    public BigDecimal calculateTotalPrice(String baseId, String creamId, List<String> decorationIds) {
        BigDecimal totalPrice = BigDecimal.ZERO;

        // 胚体价格
        CakeDiyBase base = cakeDiyBaseMapper.selectByPrimaryKey(baseId);
        if (base != null) {
            totalPrice = totalPrice.add(base.getPrice());
        }

        // 奶油价格
        CakeDiyCream cream = cakeDiyCreamMapper.selectByPrimaryKey(creamId);
        if (cream != null) {
            totalPrice = totalPrice.add(cream.getPrice());
        }

        // 装饰价格
        if (decorationIds != null && !decorationIds.isEmpty()) {
            for (String decorationId : decorationIds) {
                CakeDiyDecoration decoration = cakeDiyDecorationMapper.selectByPrimaryKey(decorationId);
                if (decoration != null) {
                    totalPrice = totalPrice.add(decoration.getPrice());
                }
            }
        }

        return totalPrice;
    }

    // 保存DIY蛋糕组合
    public void saveCakeDiy(CakeDiy cakeDiy) {
        cakeDiyMapper.insertSelective(cakeDiy);
    }

    // 根据ID获取DIY蛋糕组合
    public CakeDiy getCakeDiyById(String id) {
        return cakeDiyMapper.selectByPrimaryKey(id);
    }
}
