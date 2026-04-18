package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakePattern;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakePatternMapper extends BaseMapper<CakePattern> {

    List<CakePattern> findByCategory(@Param("category") String category);

    List<CakePattern> findByStatus(@Param("status") String status);
}
