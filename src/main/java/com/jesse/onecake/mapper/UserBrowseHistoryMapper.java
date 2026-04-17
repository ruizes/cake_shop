package com.jesse.onecake.mapper;

import com.jesse.onecake.entity.UserBrowseHistory;
import com.jesse.onecake.mapper.base.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserBrowseHistoryMapper extends BaseMapper<UserBrowseHistory> {

    @Select("SELECT category, COUNT(*) as count FROM user_browse_history WHERE user_id = #{userId} GROUP BY category ORDER BY count DESC")
    List<CategoryCount> countByCategory(@Param("userId") String userId);

    @Select("SELECT DISTINCT cake_id FROM user_browse_history WHERE user_id = #{userId} AND category = #{category} ORDER BY browse_time DESC LIMIT #{limit}")
    List<String> findRecentCakeIdsByCategory(@Param("userId") String userId, @Param("category") String category, @Param("limit") int limit);

    interface CategoryCount {
        String getCategory();
        Integer getCount();
    }
}
