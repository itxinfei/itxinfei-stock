package com.itxinfei.stock.entity.vo;

import com.itxinfei.stock.entity.base.BaseEntity;
import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * <p>Description: </p>
 * @date 2020/1/10
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Entity
@Table(name="t_authority_menu")
@Data
public class ParentAuthorityMenuVo extends BaseEntity {

    /**
     */
    private static final long serialVersionUID = 1L;

    /**
     * 上级菜单的ID
     */
    private Long parentId;

    /**
     * 菜单的编号
     */
    private String menuCode;

    /**
     * 菜单名称
     */
    private String menuName;

    /**
     * 菜单路径
     */
    private String menuUri;

}
