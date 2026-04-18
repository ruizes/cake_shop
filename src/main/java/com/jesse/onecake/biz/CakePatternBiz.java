package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakePattern;
import com.jesse.onecake.mapper.CakePatternMapper;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.List;

@Service
public class CakePatternBiz extends BaseBiz<CakePatternMapper, CakePattern> {

    public List<CakePattern> findAllActive() {
        Example example = new Example(CakePattern.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<CakePattern> findByCategory(String category) {
        Example example = new Example(CakePattern.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("category", category);
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<String> findAllCategories() {
        Example example = new Example(CakePattern.class);
        example.setDistinct(true);
        example.selectProperties("category");
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        List<CakePattern> patterns = this.mapper.selectByExample(example);
        return patterns.stream().map(CakePattern::getCategory).filter(c -> c != null).distinct().collect(java.util.stream.Collectors.toList());
    }
}
