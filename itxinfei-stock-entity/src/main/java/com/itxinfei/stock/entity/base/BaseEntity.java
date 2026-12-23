package com.itxinfei.stock.entity.base;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.io.Serializable;

/**
 * <p>Description: </p>
 * @date 2020/1/2
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
 */
@MappedSuperclass
public class BaseEntity implements Serializable {

    /**
     * 唯一主键标识
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
