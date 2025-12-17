package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.CakeDecorationMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeDecorationBiz extends BaseBiz<CakeDecorationMapper, CakeDecoration> {

    public List<CakeDecoration> getAvailableDecorations() {
        return this.mapper.selectAvailableDecorations();
    }

    public List<CakeDecoration> getDecorationsByType(String type) {
        return this.mapper.selectDecorationsByType(type);
    }
}
