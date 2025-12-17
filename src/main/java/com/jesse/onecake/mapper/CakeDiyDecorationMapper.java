package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDiyDecoration;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CakeDiyDecorationMapper extends BaseMapper<CakeDiyDecoration> {

    @Select("SELECT * FROM cake_diy_decoration WHERE diy_config_id = #{diyConfigId}")
    List<CakeDiyDecoration> selectByDiyConfigId(String diyConfigId);
}
