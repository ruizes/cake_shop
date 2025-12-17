package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDiyConfig;
import com.jesse.onecake.mapper.CakeDiyConfigMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeDiyConfigBiz extends BaseBiz<CakeDiyConfigMapper, CakeDiyConfig> {

    public List<CakeDiyConfig> getAvailableConfigs() {
        return this.mapper.selectAvailableConfigs();
    }
}
