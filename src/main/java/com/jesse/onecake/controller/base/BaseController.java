package com.jesse.onecake.controller.base;


import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.common.response.BaseResponse;
import com.jesse.onecake.common.utils.BaseContextHandler;
import com.jesse.onecake.common.utils.StringEscapeEditor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public class BaseController<Biz extends BaseBiz,Entity> {
    @Autowired
    protected Biz biz;
    @Autowired
    protected HttpServletRequest request;

    public BaseController() {
    }
    @InitBinder
    public void InitBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class,new StringEscapeEditor());
        binder.registerCustomEditor(String[].class,new StringEscapeEditor());
    }

    @RequestMapping(
            value = {""},
            method = {RequestMethod.POST}
    )
    @ResponseBody
    public BaseResponse<Entity> add(@RequestBody Entity entity) {
        this.biz.insertSelective(entity);
        return new BaseResponse().withData(entity);
    }

    @RequestMapping(
            value = {"/{id}"},
            method = {RequestMethod.GET}
    )
    @ResponseBody
    public BaseResponse<Entity> get(@PathVariable Object id) {
        BaseResponse<Entity> entityObjectRestResponse = new BaseResponse();
        Object o = this.biz.selectById(id);
        entityObjectRestResponse.withData(o);
        return entityObjectRestResponse;
    }

    @RequestMapping(
            value = {"/{id}"},
            method = {RequestMethod.PUT}
    )
    @ResponseBody
    public BaseResponse<Entity> update(@RequestBody Entity entity) {
        this.biz.updateSelectiveById(entity);
        return new BaseResponse().withData(entity);
    }

    @RequestMapping(
            value = {"/{id}"},
            method = {RequestMethod.DELETE}
    )
    @ResponseBody
    public BaseResponse<Entity> remove(@PathVariable Object id) {
        this.biz.deleteById(id);
        return new BaseResponse();
    }

    @RequestMapping(
            value = {"/all"},
            method = {RequestMethod.GET}
    )
    @ResponseBody
    public List<Entity> all() {
        return this.biz.selectAll();
    }

    @RequestMapping(
            value = {"/page"},
            method = {RequestMethod.GET}
    )

    public String getCurrentUserName() {
        return BaseContextHandler.getUsername();
    }

    public String getCurrentUserId() {
        return BaseContextHandler.getUserID();
    }
}
