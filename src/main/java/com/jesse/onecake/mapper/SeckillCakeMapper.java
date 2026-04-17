package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.SeckillCake;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface SeckillCakeMapper extends BaseMapper<SeckillCake> {

    @Update("UPDATE seckill_cake SET stock_count = stock_count - 1 WHERE id = #{id} AND stock_count > 0")
    int decreaseStock(@Param("id") String id);

    @Select("SELECT * FROM seckill_cake WHERE id = #{id}")
    SeckillCake selectById(@Param("id") String id);
}
