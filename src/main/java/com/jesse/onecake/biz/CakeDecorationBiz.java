package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.CakeDecorationMapper;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.Arrays;
import java.util.List;

@Service
public class CakeDecorationBiz extends BaseBiz<CakeDecorationMapper, CakeDecoration> {

    public List<CakeDecoration> findAllActive() {
        Example example = new Example(CakeDecoration.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<CakeDecoration> findByCategory(String category) {
        Example example = new Example(CakeDecoration.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("category", category);
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<String> findAllCategories() {
        Example example = new Example(CakeDecoration.class);
        example.setDistinct(true);
        example.selectProperties("category");
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", "normal");
        List<CakeDecoration> decorations = this.mapper.selectByExample(example);
        return decorations.stream().map(CakeDecoration::getCategory).filter(c -> c != null).distinct().collect(java.util.stream.Collectors.toList());
    }

    public List<CakeDecoration> findByIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        Example example = new Example(CakeDecoration.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andIn("id", ids);
        criteria.andEqualTo("status", "normal");
        return this.mapper.selectByExample(example);
    }

    public List<CakeDecoration> findByIdsString(String idsStr) {
        if (idsStr == null || idsStr.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        List<String> ids = Arrays.asList(idsStr.split(","));
        return findByIds(ids);
    }
}
