package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeBase;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CakeBaseMapper extends BaseMapper<CakeBase> {

    @Select("SELECT * FROM cake_base WHERE status = 'normal' ORDER BY create_time DESC")
    List<CakeBase> selectAvailableBases();
}
