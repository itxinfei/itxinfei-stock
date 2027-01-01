package com.itxinfei.stock.user.service;

import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.user.TradeUserFile;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IStockUserFileService {
    /**
     * 上传用户的身份证文件信息
     * @param userId
     * @param file
     * @return
     */
    String uploadUserIdCard(Long userId, MultipartFile file) throws Exception;

    /**
     * 根据文件ID查找文件对象
     * @param fileId
     * @return
     */
    TradeUserFile getTradeUserFile(String fileId) throws ComponentException;
}
