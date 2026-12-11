package com.itxinfei.stock.stock.entity.user;

import com.itxinfei.stock.stock.entity.base.BaseEntity;
import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * 
 * t_authority_role_menu
 *
 */
@Entity
@Table(name= "t_authority_role_menu")
@Data
public class AuthorityRoleMenu extends BaseEntity {

    /**
     * 自定义角色id
     */
    private Long roleId;

    /**
     * 菜单id
     */
    private Long menuId;

    /**
     */
    private static final long serialVersionUID = 1L;
}