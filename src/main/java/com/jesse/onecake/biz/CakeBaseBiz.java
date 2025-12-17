package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.CakeBaseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeBaseBiz extends BaseBiz<CakeBaseMapper, CakeBase> {

    public List<CakeBase> getAvailableBases() {
        return this.mapper.selectAvailableBases();
    }
}
