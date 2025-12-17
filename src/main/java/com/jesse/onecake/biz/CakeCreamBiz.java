package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeCream;
import com.jesse.onecake.mapper.CakeCreamMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeCreamBiz extends BaseBiz<CakeCreamMapper, CakeCream> {

    public List<CakeCream> getAvailableCreams() {
        return this.mapper.selectAvailableCreams();
    }
}
