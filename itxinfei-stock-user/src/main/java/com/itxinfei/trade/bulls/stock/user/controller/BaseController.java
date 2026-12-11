package com.itxinfei.trade.bulls.stock.user.controller;

import com.itxinfei.bulls.stock.common.exception.ComponentException;
import com.itxinfei.bulls.stock.common.exception.constants.ApplicationErrorCodeEnum;
import com.itxinfei.bulls.stock.common.utils.GlobalConstants;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

/**
 * <p>Description: </p>
 * @date 
 * @author 
 * @version 1.0
 * <p>Copyright:Copyright(c)2020</p>
 */
public class BaseController {

    protected String getCurrentToken(){
        // 1. 获取Request对象
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        // 2. 获取Token信息
        String token = request.getHeader("Authorization");
        if(null != token) {
            token = token.replace("Bearer", "").trim();
        }
        return token ;
    }

    protected Long getUserId() throws ComponentException {
        // 1. 从安全上下文获取内省后的令牌主体（opaque token 内省结果）
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(null == authentication || !(authentication.getPrincipal() instanceof OAuth2AuthenticatedPrincipal principal)) {
            throw new ComponentException(ApplicationErrorCodeEnum.SYS_NOT_VALID_TOKEN);
        }

        // 2. 获取Token 的增强信息（内省返回的 claims）
        Map<String, Object> addtionalInfos = principal.getAttributes();
        if(null == addtionalInfos) {
            throw new ComponentException(ApplicationErrorCodeEnum.SYS_NOT_ACCESS_USER);
        }
        // 3. 获取用户的ID信息
        Long userId = (Long) addtionalInfos.get(GlobalConstants.OAUTH_DETAILS_USER_ID);
        if(null == userId) {
            throw new ComponentException(ApplicationErrorCodeEnum.SYS_NOT_ACCESS_USER);
        }

        return userId;
    }

}
