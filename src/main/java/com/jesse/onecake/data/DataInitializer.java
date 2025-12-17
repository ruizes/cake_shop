package com.jesse.onecake.data;

import com.jesse.onecake.biz.CakeBiz;
import com.jesse.onecake.biz.UserBiz;
import com.jesse.onecake.entity.Cake;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.enums.CakeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CakeBiz cakeBiz;

    @Autowired
    private UserBiz userBiz;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 初始化蛋糕数据
        initCakeData();
        // 初始化用户数据
        initUserData();
    }

    private void initCakeData() {
        // 检查是否已有数据
        List<Cake> existingCakes = cakeBiz.selectAll();
        if (existingCakes != null && !existingCakes.isEmpty()) {
            System.out.println("蛋糕数据已存在，跳过初始化");
            return;
        }

        List<Cake> cakes = new ArrayList<>();

        Cake cake1 = new Cake();
        cake1.setId("1");
        cake1.setName("草莓鲜芝士蛋糕");
        cake1.setCategory("芝士蛋糕");
        cake1.setPrice(248.00);
        cake1.setImg("images/cake-1914463_1920.jpg");
        cake1.setBanner(CakeEnum.ON_BANNER.getValue());
        cake1.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake1);

        Cake cake2 = new Cake();
        cake2.setId("2");
        cake2.setName("抹茶慕斯蛋糕");
        cake2.setCategory("慕斯蛋糕");
        cake2.setPrice(228.00);
        cake2.setImg("images/cake-1954054_1920.jpg");
        cake2.setBanner(CakeEnum.ON_BANNER.getValue());
        cake2.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake2);

        Cake cake3 = new Cake();
        cake3.setId("3");
        cake3.setName("巧克力黑森林");
        cake3.setCategory("巧克力蛋糕");
        cake3.setPrice(268.00);
        cake3.setImg("images/strawberry-cake-3411553_1920.jpg");
        cake3.setBanner(CakeEnum.ON_BANNER.getValue());
        cake3.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake3);

        Cake cake4 = new Cake();
        cake4.setId("4");
        cake4.setName("蓝莓芝士蛋糕");
        cake4.setCategory("芝士蛋糕");
        cake4.setPrice(238.00);
        cake4.setImg("images/swede-cakes-2123191_1920.jpg");
        cake4.setBanner(CakeEnum.ON_BANNER.getValue());
        cake4.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake4);

        Cake cake5 = new Cake();
        cake5.setId("5");
        cake5.setName("芒果布丁蛋糕");
        cake5.setCategory("布丁蛋糕");
        cake5.setPrice(198.00);
        cake5.setImg("images/plum-cake-984102_1920.jpg");
        cake5.setBanner(CakeEnum.ON_BANNER.getValue());
        cake5.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake5);

        Cake cake6 = new Cake();
        cake6.setId("6");
        cake6.setName("提拉米苏蛋糕");
        cake6.setCategory("慕斯蛋糕");
        cake6.setPrice(258.00);
        cake6.setImg("images/tart-66107_1920.jpg");
        cake6.setBanner(CakeEnum.ON_BANNER.getValue());
        cake6.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake6);

        Cake cake7 = new Cake();
        cake7.setId("7");
        cake7.setName("香草奶油蛋糕");
        cake7.setCategory("奶油蛋糕");
        cake7.setPrice(218.00);
        cake7.setImg("images/waffles-1272957_1920.jpg");
        cake7.setBanner(CakeEnum.NOT_ON_BANNER.getValue());
        cake7.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake7);

        Cake cake8 = new Cake();
        cake8.setId("8");
        cake8.setName("柠檬芝士蛋糕");
        cake8.setCategory("芝士蛋糕");
        cake8.setPrice(228.00);
        cake8.setImg("images/cake3.jpg");
        cake8.setBanner(CakeEnum.NOT_ON_BANNER.getValue());
        cake8.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake8);

        Cake cake9 = new Cake();
        cake9.setId("9");
        cake9.setName("红丝绒蛋糕");
        cake9.setCategory("奶油蛋糕");
        cake9.setPrice(278.00);
        cake9.setImg("images/cake4.jpg");
        cake9.setBanner(CakeEnum.NOT_ON_BANNER.getValue());
        cake9.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake9);

        Cake cake10 = new Cake();
        cake10.setId("10");
        cake10.setName("榴莲慕斯蛋糕");
        cake10.setCategory("慕斯蛋糕");
        cake10.setPrice(288.00);
        cake10.setImg("images/cake5.jpg");
        cake10.setBanner(CakeEnum.NOT_ON_BANNER.getValue());
        cake10.setStatus(CakeEnum.NORMAL.getValue());
        cakes.add(cake10);

        // 批量插入数据
        for (Cake cake : cakes) {
            cakeBiz.insertSelective(cake);
        }

        System.out.println("蛋糕数据初始化完成，共插入 " + cakes.size() + " 条数据");
    }

    private void initUserData() {
        // 检查是否已有用户数据
        List<User> existingUsers = userBiz.selectAll();
        if (existingUsers != null && !existingUsers.isEmpty()) {
            System.out.println("用户数据已存在，跳过初始化");
            return;
        }

        User adminUser = new User();
        adminUser.setId("1");
        adminUser.setName("管理员");
        adminUser.setAge(30);
        adminUser.setUsername("admin");
        adminUser.setPassword(passwordEncoder.encode("admin123"));
        adminUser.setUserGroup("ROLE_ADMIN");
        adminUser.setGender("男");
        adminUser.setEmail("admin@onecake.com");
        adminUser.setPhone("13800138000");
        userBiz.insertSelective(adminUser);

        User testUser = new User();
        testUser.setId("2");
        testUser.setName("测试用户");
        testUser.setAge(25);
        testUser.setUsername("testuser");
        testUser.setPassword(passwordEncoder.encode("123456"));
        testUser.setUserGroup("ROLE_USER");
        testUser.setGender("女");
        testUser.setEmail("test@onecake.com");
        testUser.setPhone("13800138001");
        userBiz.insertSelective(testUser);

        System.out.println("用户数据初始化完成，共插入 2 条数据");
    }
}
