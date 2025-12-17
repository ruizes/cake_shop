package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDiyConfig;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CakeDiyConfigMapper extends BaseMapper<CakeDiyConfig> {

    @Select("SELECT * FROM cake_diy_config WHERE status = 'normal' ORDER BY create_time DESC")
    List<CakeDiyConfig> selectAvailableConfigs();
}
