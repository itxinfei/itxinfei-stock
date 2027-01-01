package com.itxinfei.stock.common.web.vo.user;

import com.itxinfei.stock.common.web.vo.BaseVo;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * <p>Description: </p>
 * @date 2020/1/7
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Data
public class TradeUserVo extends BaseVo {


    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 用户名称
     */
    @Size(min = 1, max = 32,message = "姓名长度必须为1到32")
    private String name;

    /**
     * 用户密码
     */
    @Size(min = 1, max = 32,message = "密码长度必须为1到32")
    private String userPwd;

    /**
     * 电话号码
     */
    private String phone;

    /**
     * 公司ID
     */
    private Long companyId;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 地址
     */
    private String address;



}
