package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.CakeDecorationMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeDecorationBiz extends BaseBiz<CakeDecorationMapper, CakeDecoration> {

    /**
     * 获取可用的装饰列表
     */
    public List<CakeDecoration> getAvailableDecorations() {
        return mapper.findAvailableDecorations();
    }

    /**
     * 根据类型获取装饰列表
     */
    public List<CakeDecoration> getDecorationsByType(String type) {
        return mapper.findDecorationsByType(type);
    }

    /**
     * 根据ID获取装饰详情
     */
    public CakeDecoration getDecorationById(String id) {
        return mapper.findDecorationById(id);
    }
}
