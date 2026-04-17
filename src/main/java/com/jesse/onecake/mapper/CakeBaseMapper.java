package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeBaseMapper extends BaseMapper<CakeBase> {

    List<CakeBase> findByFlavor(@Param("flavor") String flavor);

    List<CakeBase> findByStatus(@Param("status") String status);
}
