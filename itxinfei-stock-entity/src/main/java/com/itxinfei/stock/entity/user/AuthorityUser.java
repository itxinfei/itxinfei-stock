package com.itxinfei.stock.entity.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itxinfei.stock.entity.base.BaseEntity;
import com.itxinfei.stock.entity.vo.AuthorityUserRoleVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

/**
 * 
 * t_authority_user
 *
 */
@Tag(name = "HATEOAS接口-用户管理(AuthorityUser)")
@Entity
@Table(name= "t_authority_user")
@Data
@Schema(description = "AuthorityUser(用户信息)")
public class AuthorityUser extends BaseEntity {

    /**
     * 用户帐号（登录用）
     */
    @Schema(description = "用户账号", required = true)
    private String userAccount;

    @Schema(description = "机构类型", required = true)
    private String institutionTypeId;

    @Schema(description = "机构ID", required = true)
    private Long institutionId;

    /**
     * 用户密码
     */
    @Schema(description = "用户密码", required = true)
    @JsonIgnore
    private String userPassword;

    /**
     * 用户姓名
     */
    @Schema(description = "用户姓名", required = true)
    private String userName;

    /**
     * 电话号码
     */
    @Schema(description = "电话号码")
    private String phone;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱")
    private String email;

    /**
     * 最后登录时间
     */
    @Schema(hidden = true)
    private Date lastLoginTime;

    /**
     * 最后登陆IP
     */
    @Schema(hidden = true)
    private String lastLoginIp;

    /**
     * 用户创建时间
     */
    @Schema(hidden = true)
    private Date createTime;

    /**
     * 创建人的账号
     */
    @Schema(hidden = true)
    private String creatorUserAccount;

    /**
     * 状态（0无效1有效）
     */
    @Schema(hidden = true)
    private Integer status;

    /**
     * 是否管理员（0否1是）
     */
    @Schema(hidden = true)
    private Integer isAdmin;

    /**
     * 备注
     */
    @Schema(description = "备注信息 ")
    private String remark;


    @OneToMany(targetEntity= AuthorityUserRoleVo.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @NotFound(action= NotFoundAction.IGNORE)
    @JoinColumn(name = "userId", referencedColumnName="id", insertable = false, updatable = false)
    private List<AuthorityUserRoleVo> authorityUserRoleVos;

    /**
     * 角色ID
     */
    @Transient
    private Long roleId;



    /**
     */
    private static final long serialVersionUID = 1L;

}