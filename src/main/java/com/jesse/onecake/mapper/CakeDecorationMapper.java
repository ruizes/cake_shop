package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeDecorationMapper extends BaseMapper<CakeDecoration> {

    List<CakeDecoration> findByCategory(@Param("category") String category);

    List<CakeDecoration> findByStatus(@Param("status") String status);
}
