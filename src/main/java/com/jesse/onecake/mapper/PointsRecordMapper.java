package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.PointsRecord;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PointsRecordMapper extends BaseMapper<PointsRecord> {

    List<PointsRecord> findByUserId(@Param("userId") String userId);
}
