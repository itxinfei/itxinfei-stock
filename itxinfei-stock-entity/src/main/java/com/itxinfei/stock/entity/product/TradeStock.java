package com.itxinfei.stock.entity.product;

import com.itxinfei.stock.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.Date;

/**
 * 
 * t_trade_stock
 *
 */
@Tag(name = "HATEOAS接口-产品管理(TradeStock)")
@Entity
@Table(name="t_trade_stock")
@Data
@Schema(description = "TradeStock(产品信息)")
public class TradeStock extends BaseEntity {

    /**
     * 名称
     */
    @Schema(description = "产品名称")
    private String name;

    /**
     * 股票编号
     */
    @Schema(description = "股票编号")
    private String code;

    /**
     * 股票分类ID
     */
    @Schema(description = "股票分类ID")
    private Long categoryId;

    /**
     * 股票市场(0: 上交所， 1：深交所，2：港股， 3：美股）
     */
    @Schema(description = "股票市场(0: 上交所， 1：深交所，2：港股， 3：美股）")
    private Integer marketNo;

    /**
     * 交易币种（CNY:人民币， HKD：港币，USD：美元）
     */
    @Schema(description = "交易币种（CNY:人民币， HKD：港币，USD：美元）")
    private String currency;

    /**
     * 股票单位（默认为：100）
     */
    @Schema(description = "股票单位（默认为：100）")
    private Integer unit;

    /**
     * 标签(0:普通， 1：热门)
     */
    @Schema(description = "标签(0:普通， 1：热门)")
    private Integer tag;

    /**
     * 状态(0:启用， 1：禁用）
     */
    @Schema(description = "状态(0:启用， 1：禁用）")
    private Integer status;

    /**
     * 行情来源
     */
    @Schema(description = "行情来源(JH:聚合数据）")
    private String marketSource;


    @Schema(description = "涨幅")
    private Integer highRate;


    @Schema(description = "跌幅")
    private Integer lowRate;

    /**
     * 显示顺序, 升序排列
     */
    @Schema(description = "显示顺序, 升序排列")
    private Integer display_order;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private Date updateTime;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private Date craeteTime;

    /**
     */
    private static final long serialVersionUID = 1L;

}