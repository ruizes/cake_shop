package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.entity.UserBrowseHistory;
import com.jesse.onecake.mapper.UserBrowseHistoryMapper;
import com.jesse.onecake.mapper.UserMapper;
import com.lxm.idgenerator.service.intf.IdService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class BrowseHistoryBiz extends BaseBiz<UserBrowseHistoryMapper, UserBrowseHistory> {

    private static final Logger logger = LoggerFactory.getLogger(BrowseHistoryBiz.class);

    @Autowired
    private IdService idService;

    @Autowired
    private UserMapper userMapper;

    @Transactional
    public void recordBrowse(Cake cake) {
        String userId = getCurrentUserId();
        if (userId == null || cake == null) {
            return;
        }

        UserBrowseHistory history = new UserBrowseHistory();
        history.setId(idService.genId());
        history.setUserId(userId);
        history.setCakeId(cake.getId().toString());
        history.setCategory(cake.getCategory());
        history.setBrowseTime(new Date());
        history.setCreateTime(new Date());

        try {
            this.mapper.insertSelective(history);
        } catch (Exception e) {
            logger.error("记录浏览历史失败", e);
        }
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
