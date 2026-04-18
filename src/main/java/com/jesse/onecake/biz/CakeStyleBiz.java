package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeStyle;
import com.jesse.onecake.mapper.CakeStyleMapper;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.List;

@Service
public class CakeStyleBiz extends BaseBiz<CakeStyleMapper, CakeStyle> {

    public List<CakeStyle> findAllActive() {
        Example example = new Example(CakeStyle.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<CakeStyle> findByCategory(String category) {
        Example example = new Example(CakeStyle.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("category", category);
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<String> findAllCategories() {
        Example example = new Example(CakeStyle.class);
        example.setDistinct(true);
        example.selectProperties("category");
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        List<CakeStyle> styles = this.mapper.selectByExample(example);
        return styles.stream().map(CakeStyle::getCategory).filter(c -> c != null).distinct().collect(java.util.stream.Collectors.toList());
    }
}
