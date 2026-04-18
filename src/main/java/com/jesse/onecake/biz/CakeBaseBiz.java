package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.CakeBaseMapper;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.List;

@Service
public class CakeBaseBiz extends BaseBiz<CakeBaseMapper, CakeBase> {

    public List<CakeBase> findAllActive() {
        Example example = new Example(CakeBase.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        example.orderBy("flavor").asc().orderBy("sizeValue").asc();
        return this.mapper.selectByExample(example);
    }

    public List<CakeBase> findByFlavor(String flavor) {
        Example example = new Example(CakeBase.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("flavor", flavor);
        criteria.andEqualTo("status", "normal");
        example.orderBy("sizeValue").asc();
        return this.mapper.selectByExample(example);
    }

    public List<String> findAllFlavors() {
        Example example = new Example(CakeBase.class);
        example.setDistinct(true);
        example.selectProperties("flavor");
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        List<CakeBase> bases = this.mapper.selectByExample(example);
        return bases.stream().map(CakeBase::getFlavor).distinct().collect(java.util.stream.Collectors.toList());
    }
}
