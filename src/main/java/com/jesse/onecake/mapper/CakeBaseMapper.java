package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeBaseMapper extends BaseMapper<CakeBase> {

    /**
     * 查询可用的蛋糕胚体列表
     */
    List<CakeBase> findAvailableBases();

    /**
     * 根据ID查询胚体详情
     */
    CakeBase findBaseById(@Param("id") String id);
}
