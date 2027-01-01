package com.itxinfei.stock.common.exception;
/**
 * <p>Description: 抽象异常类 </p>
 * @date 2020/1/2
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public abstract class AbstractException extends Exception {
    private static final long serialVersionUUID = -1L;

    public AbstractException(String message) {
        super(message);
    }

}
