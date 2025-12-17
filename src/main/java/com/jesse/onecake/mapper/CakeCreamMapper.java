package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeCream;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CakeCreamMapper extends BaseMapper<CakeCream> {

    @Select("SELECT * FROM cake_cream WHERE status = 'normal' ORDER BY create_time DESC")
    List<CakeCream> selectAvailableCreams();
}
