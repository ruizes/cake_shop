package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeCream;
import com.jesse.onecake.mapper.CakeCreamMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakeCreamBiz extends BaseBiz<CakeCreamMapper, CakeCream> {

    /**
     * 获取可用的奶油列表
     */
    public List<CakeCream> getAvailableCreams() {
        return mapper.findAvailableCreams();
    }

    /**
     * 根据ID获取奶油详情
     */
    public CakeCream getCreamById(String id) {
        return mapper.findCreamById(id);
    }
}
