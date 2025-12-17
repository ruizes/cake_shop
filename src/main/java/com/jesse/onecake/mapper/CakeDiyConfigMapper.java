package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDiyConfig;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CakeDiyConfigMapper extends BaseMapper<CakeDiyConfig> {

    /**
     * 根据ID查询DIY蛋糕配置详情
     */
    CakeDiyConfig findDiyConfigById(@Param("id") String id);

    /**
     * 保存DIY蛋糕配置
     */
    void saveDiyConfig(CakeDiyConfig diyConfig);

    /**
     * 更新DIY蛋糕配置
     */
    void updateDiyConfig(CakeDiyConfig diyConfig);
}
