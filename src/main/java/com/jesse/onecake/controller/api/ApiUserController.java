package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.UserBiz;
import com.jesse.onecake.common.config.security.UserUtils;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.entity.User;
import com.jesse.onecake.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class ApiUserController {

    @Autowired
    private UserBiz userBiz;

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/register")
    public BaseResponse register(@RequestParam String username, 
                                  @RequestParam String phone, 
                                  @RequestParam String pass) {
        String result = userBiz.register(username, phone, pass);
        if ("login".equals(result)) {
            return BaseResponse.succ().withData("注册成功");
        }
        return BaseResponse.error("用户名已存在");
    }

    @GetMapping("/info")
    public BaseResponse info() {
        User user = userMapper.findByName(UserUtils.getUserName());
        Map<String, Object> result = new HashMap<>();
        result.put("id", user.getId());
        result.put("username", user.getUsername());
        result.put("name", user.getName());
        result.put("age", user.getAge());
        result.put("phone", user.getPhone());
        result.put("gender", user.getGender());
        result.put("address", user.getAddress());
        result.put("email", user.getEmail());
        result.put("userGroup", user.getUserGroup());
        return BaseResponse.succ().withData(result);
    }

    @PostMapping("/info/update")
    public BaseResponse changeInfo(@RequestBody User user) {
        User currentUser = userMapper.findByName(UserUtils.getUserName());
        if (user.getName() != null) currentUser.setName(user.getName());
        if (user.getAge() != null) currentUser.setAge(user.getAge());
        if (user.getPhone() != null) currentUser.setPhone(user.getPhone());
        if (user.getGender() != null) currentUser.setGender(user.getGender());
        if (user.getAddress() != null) currentUser.setAddress(user.getAddress());
        if (user.getEmail() != null) currentUser.setEmail(user.getEmail());
        userBiz.updateSelectiveById(currentUser);
        return BaseResponse.succ().withData("更新成功");
    }

    @PostMapping("/password/change")
    public BaseResponse changePassword(@RequestParam String oldPass, 
                                        @RequestParam String newPass) {
        User user = userMapper.findByName(UserUtils.getUserName());
        BCryptPasswordEncoder bcr = new BCryptPasswordEncoder();
        if (oldPass != null && bcr.matches(oldPass, user.getPassword())) {
            user.setPassword(bcr.encode(newPass));
            userBiz.updateSelectiveById(user);
            return BaseResponse.succ().withData("密码修改成功");
        }
        return BaseResponse.error("原密码错误");
    }
}
