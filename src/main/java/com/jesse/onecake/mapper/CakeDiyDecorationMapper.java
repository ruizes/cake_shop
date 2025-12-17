package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.CakeDiyDecoration;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CakeDiyDecorationMapper extends BaseMapper<CakeDiyDecoration> {

    /**
     * 根据DIY配置ID查询装饰列表
     */
    List<CakeDiyDecoration> findDecorationsByDiyConfigId(@Param("diyConfigId") String diyConfigId);

    /**
     * 批量保存DIY蛋糕装饰关联
     */
    void batchSaveDecorations(@Param("decorations") List<CakeDiyDecoration> decorations);

    /**
     * 根据DIY配置ID删除所有装饰关联
     */
    void deleteDecorationsByDiyConfigId(@Param("diyConfigId") String diyConfigId);
}
