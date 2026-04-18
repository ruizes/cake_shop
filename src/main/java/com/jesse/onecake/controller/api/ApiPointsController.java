package com.jesse.onecake.controller.api;

import com.jesse.onecake.biz.PointsBiz;
import com.jesse.onecake.common.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/points")
@CrossOrigin
public class ApiPointsController {

    @Autowired
    private PointsBiz pointsBiz;

    @GetMapping("/info")
    public BaseResponse getPointsInfo() {
        Map<String, Object> result = pointsBiz.getPointsInfo();
        return BaseResponse.succ().withData(result);
    }

    @PostMapping("/exchange/{cakeId}")
    public BaseResponse exchangeCake(@PathVariable("cakeId") String cakeId) {
        Map<String, Object> result = pointsBiz.exchangeCake(cakeId);
        if ((Boolean) result.get("success")) {
            return BaseResponse.succ().withData(result);
        } else {
            return BaseResponse.error((String) result.get("message"));
        }
    }
}
