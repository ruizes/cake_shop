package com.jesse.onecake.biz;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.jesse.onecake.common.config.DashScopeProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Slf4j
@Service
public class AIService {

    @Autowired
    private DashScopeProperties dashScopeProperties;

    private static final String SYSTEM_PROMPT = "你是一个温馨、有创意的贺卡祝福语生成助手。用户会提供一些场景信息（如'送给妈妈的生日蛋糕'），你需要根据这些信息生成一段温馨、感人、贴合场景的贺卡祝福语。要求：1. 字数控制在50-150字之间；2. 语言温馨、真诚、有情感；3. 适合写在蛋糕贺卡上；4. 直接输出祝福语，不需要额外解释。";

    public String generateCardMessage(String userPrompt) {
        if (userPrompt == null || userPrompt.trim().isEmpty()) {
            return "";
        }

        try {
            Generation gen = new Generation();
            Message systemMsg = Message.builder()
                    .role(Role.SYSTEM.getValue())
                    .content(SYSTEM_PROMPT)
                    .build();

            Message userMsg = Message.builder()
                    .role(Role.USER.getValue())
                    .content("请根据以下场景生成贺卡祝福语：" + userPrompt)
                    .build();

            GenerationParam param = GenerationParam.builder()
                    .apiKey(dashScopeProperties.getApiKey())
                    .model(dashScopeProperties.getModel())
                    .messages(Arrays.asList(systemMsg, userMsg))
                    .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                    .build();

            GenerationResult result = gen.call(param);
            if (result != null && result.getOutput() != null 
                    && result.getOutput().getChoices() != null 
                    && !result.getOutput().getChoices().isEmpty()) {
                String message = result.getOutput().getChoices().get(0).getMessage().getContent();
                log.info("AI生成祝福语成功，输入: {}, 输出: {}", userPrompt, message);
                return message;
            }
        } catch (NoApiKeyException e) {
            log.error("未配置通义千问API Key", e);
            return "AI服务未配置，请联系管理员";
        } catch (ApiException | InputRequiredException e) {
            log.error("调用通义千问API失败", e);
            return "AI服务暂时不可用，请稍后重试";
        }

        return "";
    }
}
