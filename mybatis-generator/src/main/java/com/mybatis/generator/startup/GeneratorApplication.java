package com.mybatis.generator.startup;

import org.mybatis.generator.api.MyBatisGenerator;
import org.mybatis.generator.config.Configuration;
import org.mybatis.generator.config.xml.ConfigurationParser;
import org.mybatis.generator.internal.DefaultShellCallback;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>Description: 代码生成器的启动类 </p>
 * @date 2020/1/3
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public class GeneratorApplication {
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GeneratorApplication.class);


    public static void main(String[] args) {
        try {
            // 注意windows下， 如果代码读取targetProject配置进行输出, 则需要加上工程名， targetProject="mybatis-generator\output"，如果通过MAVEN PLUGIN生成不用加工程名

            // 记录生成过程中的警告信息
            List<String> warnings = new ArrayList<String>();

            boolean overwrite = true;
            // 配置转换器
            ConfigurationParser cp = new ConfigurationParser(warnings);
            // 获取具体的代码生成配置规则
            Configuration config = cp.parseConfiguration(GeneratorApplication.class.getClassLoader().getResourceAsStream("generatorConfig_pgSql.xml"));
            // 回调方法
            DefaultShellCallback callback = new DefaultShellCallback(overwrite);
            // 创建mybatis generator生成器
            MyBatisGenerator myBatisGenerator = new MyBatisGenerator(config, callback, warnings);
            // 开始执行代码的生成
            myBatisGenerator.generate(null);
            // 打印输出的警告信息
            if(warnings.size() >0 ) {
                log.info());
                for(String warn : warnings) {
                    log.info("{}", warn);
                }
            }

        } catch (Exception e) {
            // 捕获异常
            log.error("for", e);
        }

    }
}
