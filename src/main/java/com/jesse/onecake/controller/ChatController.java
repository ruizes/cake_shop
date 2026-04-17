package com.jesse.onecake.controller;

import com.jesse.onecake.biz.ChatBiz;
import com.jesse.onecake.common.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "chat")
public class ChatController {

    @Autowired
    private ChatBiz chatBiz;

    @RequestMapping("")
    public String chatPage() {
        return "chat";
    }

    @RequestMapping(value = "/send", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse<String> sendMessage(@RequestParam("message") String message) {
        String response = chatBiz.getResponse(message);
        return new BaseResponse<String>().withData(response);
    }
}
