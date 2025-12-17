package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.CakeBaseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeBaseBiz extends BaseBiz<CakeBaseMapper, CakeBase> {

    /**
     * 获取可用的蛋糕胚体列表
     */
    public List<CakeBase> getAvailableBases() {
        return mapper.findAvailableBases();
    }

    /**
     * 根据ID获取胚体详情
     */
    public CakeBase getBaseById(String id) {
        return mapper.findBaseById(id);
    }
}
