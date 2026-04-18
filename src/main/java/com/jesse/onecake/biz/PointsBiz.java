package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.PointsRecord;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.mapper.CakeMapper;
import com.jesse.onecake.mapper.PointsRecordMapper;
import com.jesse.onecake.mapper.UserMapper;
import com.lxm.idgenerator.service.intf.IdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PointsBiz extends BaseBiz<PointsRecordMapper, PointsRecord> {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private CakeMapper cakeMapper;
    @Autowired
    private PointsRecordMapper pointsRecordMapper;
    @Autowired
    private IdService idService;

    public Map<String, Object> getPointsInfo() {
        User user = userMapper.findByName(UserUtils.getUserName());
        if (user.getPoints() == null) {
            user.setPoints(0);
        }

        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andGreaterThan("pointsExchange", 0);
        criteria.andEqualTo("status", "normal");
        List<Cake> exchangeCakes = cakeMapper.selectByExample(example);

        List<PointsRecord> pointsRecords = pointsRecordMapper.findByUserId(user.getId().toString());

        Map<String, Object> result = new HashMap<>();
        result.put("points", user.getPoints());
        result.put("exchangeCakes", exchangeCakes);
        result.put("pointsRecords", pointsRecords);
        return result;
    }

    @Transactional
    public Map<String, Object> exchangeCake(String cakeId) {
        User user = userMapper.findByName(UserUtils.getUserName());
        Cake cake = cakeMapper.selectByPrimaryKey(cakeId);

        Map<String, Object> result = new HashMap<>();

        if (cake == null || cake.getPointsExchange() == null || cake.getPointsExchange() <= 0) {
            result.put("success", false);
            result.put("message", "该蛋糕不可用积分兑换");
            return result;
        }

        int userPoints = user.getPoints() == null ? 0 : user.getPoints();
        if (userPoints < cake.getPointsExchange()) {
            result.put("success", false);
            result.put("message", "积分不足，无法兑换");
            return result;
        }

        user.setPoints(userPoints - cake.getPointsExchange());
        userMapper.updateByPrimaryKeySelective(user);

        PointsRecord pointsRecord = new PointsRecord();
        pointsRecord.setId(idService.genId());
        pointsRecord.setUserId(user.getId().toString());
        pointsRecord.setPoints(-cake.getPointsExchange());
        pointsRecord.setType("CONSUME");
        pointsRecord.setDescription("积分兑换蛋糕：" + cake.getName());
        pointsRecord.setCreateTime(new Date());
        pointsRecordMapper.insertSelective(pointsRecord);

        result.put("success", true);
        result.put("message", "兑换成功！已扣除" + cake.getPointsExchange() + "积分，您将获得：" + cake.getName());
        result.put("points", user.getPoints());
        return result;
    }

    public User getCurrentUserWithPoints() {
        User user = userMapper.findByName(UserUtils.getUserName());
        if (user.getPoints() == null) {
            user.setPoints(0);
        }
        return user;
    }
}
