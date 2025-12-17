package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDecoration;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CakeDecorationMapper extends BaseMapper<CakeDecoration> {

    @Select("SELECT * FROM cake_decoration WHERE status = 'normal' ORDER BY create_time DESC")
    List<CakeDecoration> selectAvailableDecorations();

    @Select("SELECT * FROM cake_decoration WHERE status = 'normal' AND type = #{type} ORDER BY create_time DESC")
    List<CakeDecoration> selectDecorationsByType(String type);
}
