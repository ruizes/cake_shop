package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.DiyCake;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DiyCakeMapper extends BaseMapper<DiyCake> {

    List<DiyCake> findByUserId(@Param("userId") String userId);

    DiyCake findByIdAndUserId(@Param("id") String id, @Param("userId") String userId);
}
