package com.itxinfei.stock.entity.system;

import lombok.Data;

/**
 * <p>Description: </p>
 * @date 2020/1/7
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
 */
@Data
public class TradeSeq {

    /**
     * 业务编号
     */
    private String code;

    /**
     * 序列值
     */
    private Long nextId;
}
