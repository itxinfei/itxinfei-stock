package com.itxinfei.stock.entity.user;

import com.itxinfei.stock.entity.base.BaseEntity;
import com.itxinfei.stock.entity.vo.InstitutionVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import jakarta.persistence.*;

/**
 * 
 * t_authority_role
 *
 */
@Tag(name = "HATEOAS接口-角色管理(AuthorityRole)")
@Entity
@Table(name="t_authority_role")
@Data
public class AuthorityRole extends BaseEntity {

    /**
     */
    private static final long serialVersionUID = 1L;

    /**
     * 机构类型id
     */
    private String institutionTypeId;

    /**
     * 对应机构类型下的机构id
     */
    private Long institutionId;


    @ManyToOne(fetch = FetchType.EAGER)
    @NotFound(action= NotFoundAction.IGNORE)
    @JoinColumn(name = "institutionId", referencedColumnName="id", insertable = false, updatable = false)
    private InstitutionVo institutionVo;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色描述
     */
    private String roleDec;

    /**
     * 1：机构下的管理员角色，0: 普通角色
     */
    private Integer isAdmin;



}