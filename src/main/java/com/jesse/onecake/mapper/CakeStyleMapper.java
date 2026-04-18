package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeStyle;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeStyleMapper extends BaseMapper<CakeStyle> {

    List<CakeStyle> findByCategory(@Param("category") String category);

    List<CakeStyle> findByStatus(@Param("status") String status);
}
