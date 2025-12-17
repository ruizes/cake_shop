package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeDecorationMapper extends BaseMapper<CakeDecoration> {

    /**
     * 查询可用的装饰列表
     */
    List<CakeDecoration> findAvailableDecorations();

    /**
     * 根据类型查询装饰列表
     */
    List<CakeDecoration> findDecorationsByType(@Param("type") String type);

    /**
     * 根据ID查询装饰详情
     */
    CakeDecoration findDecorationById(@Param("id") String id);
}
