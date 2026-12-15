package com.itxinfei.stock.task.job.finance;

import com.itxinfei.stock.task.service.IAccountSettlementService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <p>Description: 生成账户交割单数据信息, 执行时间放在休市之后(0 0 22 * * ? )</p>
 * <p>XXL-JOB 3.x 迁移：{@code @JobHandler + IJobHandler + ReturnT} 改为 {@code @XxlJob + void}，
 * 参数改由 {@code XxlJobHelper.getJobParam()} 获取，结果用 handleSuccess / handleFail 回传。</p>
 * @version 2.0
 */
@Component
@Log4j2
public class AccountSettlementJob {

    /** 调度中心配置的任务名 */
    public static final String JOB_NAME = "accountSettlementJob";

    @Autowired
    private IAccountSettlementService accountSettlementService;

    @XxlJob(JOB_NAME)
    public void execute() {
        String params = XxlJobHelper.getJobParam();
        log.info("Process in AccountSettlementJob.execute method, params: " + params);
        try {
            // 生成账户的交割单信息
            accountSettlementService.generateAccountSettlement(params);
            XxlJobHelper.handleSuccess("交割单生成完成");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            XxlJobHelper.handleFail("交割单生成失败: " + e.getMessage());
        }
    }
}
