package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDiyDecoration;
import com.jesse.onecake.mapper.CakeDiyDecorationMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeDiyDecorationBiz extends BaseBiz<CakeDiyDecorationMapper, CakeDiyDecoration> {

    public List<CakeDiyDecoration> getDecorationsByDiyConfigId(String diyConfigId) {
        return this.mapper.selectByDiyConfigId(diyConfigId);
    }
}
