package com.itxinfei.stock.entity.user;

import com.itxinfei.stock.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * 
 * t_authority_menu_operation
 *
 */
@Tag(name = "HATEOAS接口-菜单操作管理(AuthorityMenuOperation)")
@Entity
@Table(name="t_authority_menu_operation")
@Data
public class AuthorityMenuOperation extends BaseEntity {

    /**
     * 自定义菜单id
     */
    private Long menuId;

    /**
     * 操作名称
     */
    private String operationName;

    /**
     * 操作URI地址
     */
    private String operationUri;

    /**
     * 操作图标
     */
    private String operationIco;

    /**
     * 状态（0无效1有效）
     */
    private Integer status;

    /**
     * 权限菜单url
     */
    private String operationResouceUrl;

    /**
     */
    private static final long serialVersionUID = 1L;
}