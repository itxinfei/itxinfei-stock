package com.itxinfei.stock.admin.user.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.user.AuthorityUser;
import com.itxinfei.stock.common.web.vo.ApiRespResult;
import com.itxinfei.stock.admin.user.service.IAuthorityUserService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.log4j.Log4j2;

/**
 * <p>Description: </p>
 * @date  
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name   
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Tag(name = "用户管理接口")
@RestController
@RequestMapping("/authorityUser")
@Log4j2
@Validated
public class AuthorityUserController extends BaseController {

    /**
     * 用户服务层接口
     */
    @Autowired
    private IAuthorityUserService authorityUserService;

    @PostMapping(value = "/addUser")
    @Operation(summary = "新建用户接口")
    public ApiRespResult addUser(@Valid AuthorityUser user) {

        ApiRespResult  result = null;
        try {
            AuthorityUser loginUser = getUser();
            // 用户登陆处理
            authorityUserService.addUser(user, loginUser);
            result = ApiRespResult.success();
        }catch(ComponentException e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.error(e.getErrorCodeEnum());
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.sysError(e.getMessage());
        }
        return result;
    }



    @PostMapping(value = "/login")
    @Operation(summary = "用户登陆接口")
    @Parameters({
            @Parameter(description = "用户账号", name = "userAccount", required = true),
            @Parameter(description = "用户密码", name = "password", required = true)
    })
    public ApiRespResult login(@Size(min = 1, max = 32,message = "账号长度必须为1到32")
                               @RequestParam("userAccount") String userAccount,
                               @Size(min = 1, max = 32,message = "密码长度必须为1到32")
                               @RequestParam("password")String password) {

        ApiRespResult  result = null;
        try {
            // 用户登陆处理
            AuthorityUser authorityUser = authorityUserService.userLogin(userAccount, password, getClientIP());
            // 保存用户登陆信息至session
            getSession().setAttribute(getSession().getId(), authorityUser);
            result = ApiRespResult.success();
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.sysError(e.getMessage());
        }
        return result;
    }


    @PostMapping(value="/resetPwd")
    @Operation(summary = "重置密码接口")
    @Parameter(description = "用户账号", name = "account", required = true)
    public ApiRespResult resetPwd(String account) throws Exception{

        ApiRespResult  result = null;
        try {
            AuthorityUser loginUser = getUser();
            // 用户登陆处理
            authorityUserService.resetPwd(account, loginUser);
            result = ApiRespResult.success();
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.sysError(e.getMessage());
        }
        return result;
    }

}
