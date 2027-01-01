package com.itxinfei.stock.proxy.mq;

import com.itxinfei.stock.common.utils.GlobalConstants;
import com.itxinfei.stock.entity.quote.TradeStockQuoteLast;
import com.itxinfei.stock.proxy.netty.StockProxyServerHandler;
import com.itxinfei.stock.struct.netty.trade.ResponseMessage;
import com.itxinfei.stock.struct.netty.trade.StockHeadProto;
import com.itxinfei.stock.struct.netty.trade.StockQuoteProto;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;


/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Service
@Log4j2
public class ProxyQuoteConsumer {

    /**
     * 行情数据包自增ID(主要校验消息的连续性, 同时作为消息的唯一标识)
     */
    private Long seqId = 1l;
    public void receiveInput(TradeStockQuoteLast receiveMsg) {
        log.info("Process in ProxyQuoteConsumer.receiveInput method, receiveMsg : " + receiveMsg);
        // 1. 生成消息的序列ID( 在实际生产环境当中, 消息序列ID保持唯一性, 便于追踪, 维护和排查消息)
        long stockSeqId = seqId ++ ;
        // 2. 构造行情的数据包(用于下发给客户端使用)
        StockQuoteProto.QuoteRealtimeResp.Builder realtimeResp = StockQuoteProto.QuoteRealtimeResp.newBuilder();
        // 3. 复制接收的行情数据, 转换为下发至客户端的数据结构, 组装数据消息
        BeanUtils.copyProperties(receiveMsg, realtimeResp);
        StockHeadProto.StockHead stockHead = StockHeadProto.StockHead.newBuilder()
                .setRequestType(StockHeadProto.RequestType.QUOTE_REALTIME)
                .setSeqId(stockSeqId).setStatus(GlobalConstants.STATUS_OK).build();
        ResponseMessage responseMessage = ResponseMessage.newBuilder().setStockHead(stockHead)
                .setQuoteRealtimeResp(realtimeResp.build()).build();
        // 4. 消息组装完成之后, 广播群发行情的数据, 下发至所有的登录在线的客户端
        StockProxyServerHandler.channels.forEach(channel -> {
            channel.writeAndFlush(responseMessage);
        });
    }
}
