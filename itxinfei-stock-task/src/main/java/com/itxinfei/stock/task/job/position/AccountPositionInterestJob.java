package com.itxinfei.stock.task.job.position;

import com.itxinfei.stock.task.service.IAccountPositionInterestService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <p>Description: 生成账户持仓利息</p>
 * <p>XXL-JOB 3.x 迁移：{@code @JobHandler + IJobHandler + ReturnT} 改为 {@code @XxlJob + void}。</p>
 * @version 2.0
 */
@Component
@Log4j2
public class AccountPositionInterestJob {

    /** 调度中心配置的任务名 */
    public static final String JOB_NAME = "accountPositionInterestJob";

    @Autowired
    private IAccountPositionInterestService accountPositionInterestService;

    @XxlJob(JOB_NAME)
    public void execute() {
        String params = XxlJobHelper.getJobParam();
        log.info("Process in AccountPositionInterestJob.execute method, params: " + params);
        try {
            // 生成账户持仓利息
            accountPositionInterestService.generateAccountPositionInterest(params);
            XxlJobHelper.handleSuccess("持仓利息生成完成");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            XxlJobHelper.handleFail("持仓利息生成失败: " + e.getMessage());
        }
    }
}
