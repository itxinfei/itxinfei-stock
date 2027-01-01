package com.itxinfei.stock.admin.user.controller;

import com.itxinfei.stock.entity.user.AuthorityUserRole;
import com.itxinfei.stock.common.web.vo.ApiRespResult;
import com.itxinfei.stock.admin.user.service.IAuthorityLogicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("/authorityLogic")
@Log4j2
public class AuthorityLogicController extends BaseController {
    @Autowired
    private IAuthorityLogicService authorityLogicService;

    /**
     * 保存角色权限
     */
    @PostMapping(value = "/savePrivileges")
    @Operation(summary = "保存角色权限")
    public ApiRespResult savePrivileges(@Parameter(description = "权限列表", required = true) @RequestParam("roleAuth") String roleAuth,
                                        @Parameter(description = "角色ID", required = true) @RequestParam("roleId") String roleId) {

        ApiRespResult  result = null;
        try {
            authorityLogicService.saveProvileges(roleAuth, roleId);
            result = ApiRespResult.success();
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.sysError(e.getMessage());
        }
        return result;

    }

    /**
     * 分配用户与角色的关联关系接口
     * @param authorityUserRole
     * @return
     */
    @PostMapping(value = "/userAssignRoles")
    @Operation(summary = "用户分配角色操作")
    public ApiRespResult userAssignRoles(AuthorityUserRole authorityUserRole) {

        ApiRespResult  result = null;
        try {
            // 调用分配用户角色的业务接口
            authorityLogicService.userAssignRoles(authorityUserRole, getUser());
            result = ApiRespResult.success();
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            result = ApiRespResult.sysError(e.getMessage());
        }
        return result;

    }
}
