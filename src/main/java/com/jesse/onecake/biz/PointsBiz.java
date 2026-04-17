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
import org.springframework.ui.Model;
import tk.mybatis.mapper.entity.Example;

import java.util.Date;
import java.util.List;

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

    public String getPointsInfo(Model model) {
        User user = userMapper.findByName(UserUtils.getUserName());
        if (user.getPoints() == null) {
            user.setPoints(0);
        }
        model.addAttribute("currentUser", user);

        Example example = new Example(Cake.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andGreaterThan("pointsExchange", 0);
        criteria.andEqualTo("status", "normal");
        List<Cake> exchangeCakes = cakeMapper.selectByExample(example);
        model.addAttribute("exchangeCakes", exchangeCakes);

        List<PointsRecord> pointsRecords = pointsRecordMapper.findByUserId(user.getId().toString());
        model.addAttribute("pointsRecords", pointsRecords);

        return "/user/points";
    }

    @Transactional
    public String exchangeCake(String cakeId, Model model) {
        User user = userMapper.findByName(UserUtils.getUserName());
        Cake cake = cakeMapper.selectByPrimaryKey(cakeId);

        if (cake == null || cake.getPointsExchange() == null || cake.getPointsExchange() <= 0) {
            model.addAttribute("errorMsg", "该蛋糕不可用积分兑换");
            return getPointsInfo(model);
        }

        int userPoints = user.getPoints() == null ? 0 : user.getPoints();
        if (userPoints < cake.getPointsExchange()) {
            model.addAttribute("errorMsg", "积分不足，无法兑换");
            return getPointsInfo(model);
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

        model.addAttribute("successMsg", "兑换成功！已扣除" + cake.getPointsExchange() + "积分，您将获得：" + cake.getName());
        return getPointsInfo(model);
    }

    public User getCurrentUserWithPoints() {
        User user = userMapper.findByName(UserUtils.getUserName());
        if (user.getPoints() == null) {
            user.setPoints(0);
        }
        return user;
    }
}
