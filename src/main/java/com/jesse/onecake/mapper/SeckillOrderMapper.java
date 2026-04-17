package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.SeckillOrder;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface SeckillOrderMapper extends BaseMapper<SeckillOrder> {

    @Select("SELECT * FROM seckill_order WHERE seckill_cake_id = #{seckillCakeId} AND user_id = #{userId}")
    SeckillOrder selectBySeckillCakeIdAndUserId(@Param("seckillCakeId") String seckillCakeId, @Param("userId") String userId);

    @Select("SELECT COUNT(*) FROM seckill_order WHERE seckill_cake_id = #{seckillCakeId} AND user_id = #{userId}")
    int countBySeckillCakeIdAndUserId(@Param("seckillCakeId") String seckillCakeId, @Param("userId") String userId);
}
