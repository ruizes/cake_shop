package com.jesse.onecake.biz;

import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.enums.CakeEnum;
import com.jesse.onecake.mapper.CakeMapper;
import com.jesse.onecake.mapper.UserBrowseHistoryMapper;
import com.jesse.onecake.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

@Service
public class RecommendationBiz {

    private static final Logger logger = LoggerFactory.getLogger(RecommendationBiz.class);

    @Autowired
    private UserBrowseHistoryMapper userBrowseHistoryMapper;

    @Autowired
    private CakeMapper cakeMapper;

    @Autowired
    private UserMapper userMapper;

    private static final int DEFAULT_RECOMMEND_COUNT = 6;

    public List<Cake> getPersonalizedRecommendations() {
        return getPersonalizedRecommendations(DEFAULT_RECOMMEND_COUNT);
    }

    public List<Cake> getPersonalizedRecommendations(int count) {
        String userId = getCurrentUserId();
        
        if (userId == null) {
            return getDefaultRecommendations(count);
        }

        List<UserBrowseHistoryMapper.CategoryCount> categoryCounts = userBrowseHistoryMapper.countByCategory(userId);
        
        if (categoryCounts == null || categoryCounts.isEmpty()) {
            return getDefaultRecommendations(count);
        }

        List<String> preferredCategories = new ArrayList<>();
        for (UserBrowseHistoryMapper.CategoryCount cc : categoryCounts) {
            preferredCategories.add(cc.getCategory());
        }

        List<Cake> allRecommendations = new ArrayList<>();
        Set<String> addedCakeIds = new HashSet<>();
        int remaining = count;

        for (String category : preferredCategories) {
            if (remaining <= 0) break;
            
            int categoryCount = Math.min(remaining, count / preferredCategories.size() + 1);
            List<Cake> categoryCakes = getCakesByCategoryExcludingUserViewed(userId, category, categoryCount, addedCakeIds);
            
            for (Cake cake : categoryCakes) {
                if (!addedCakeIds.contains(cake.getId().toString())) {
                    allRecommendations.add(cake);
                    addedCakeIds.add(cake.getId().toString());
                    remaining--;
                }
            }
        }

        if (remaining > 0) {
            List<Cake> defaultCakes = getDefaultRecommendations(remaining);
            for (Cake cake : defaultCakes) {
                if (!addedCakeIds.contains(cake.getId().toString())) {
                    allRecommendations.add(cake);
                    addedCakeIds.add(cake.getId().toString());
                    remaining--;
                    if (remaining <= 0) break;
                }
            }
        }

        return allRecommendations;
    }

    private List<Cake> getCakesByCategoryExcludingUserViewed(String userId, String category, int count, Set<String> excludeIds) {
        List<Cake> result = new ArrayList<>();
        
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("category", category);
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        example.orderBy("id").desc();

        List<Cake> cakes = cakeMapper.selectByExample(example);
        
        for (Cake cake : cakes) {
            if (result.size() >= count) break;
            if (!excludeIds.contains(cake.getId().toString())) {
                result.add(cake);
            }
        }

        return result;
    }

    public List<Cake> getDefaultRecommendations(int count) {
        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status", CakeEnum.NORMAL.getValue());
        example.orderBy("id").desc();

        List<Cake> allCakes = cakeMapper.selectByExample(example);
        
        if (allCakes.size() <= count) {
            return allCakes;
        }

        List<Cake> result = new ArrayList<>();
        Random random = new Random();
        Set<Integer> selected = new HashSet<>();
        
        while (result.size() < count && selected.size() < allCakes.size()) {
            int index = random.nextInt(allCakes.size());
            if (!selected.contains(index)) {
                selected.add(index);
                result.add(allCakes.get(index));
            }
        }

        return result;
    }

    private String getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null || "anonymousUser".equals(auth.getPrincipal())) {
            return null;
        }
        try {
            String username = UserUtils.getUserName();
            User user = userMapper.findByName(username);
            if (user != null) {
                return user.getId().toString();
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
}
