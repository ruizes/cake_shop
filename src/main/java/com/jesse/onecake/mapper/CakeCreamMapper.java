package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeCream;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeCreamMapper extends BaseMapper<CakeCream> {

    /**
     * 查询可用的奶油列表
     */
    List<CakeCream> findAvailableCreams();

    /**
     * 根据ID查询奶油详情
     */
    CakeCream findCreamById(@Param("id") String id);
}
