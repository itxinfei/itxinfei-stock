# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: 148 个 Java 类 Javadoc 版权占位行统一为心飞版权
- fix(docs): 官网内容对齐真实仓库（23 模块）
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- docs: README 订正根 POM 继承关系（实为继承 spring-boot-starter-parent 4.0.10）
- docs: 订正 README/CI 中「无 Boot parent」与 pom 矛盾（实际继承 spring-boot-starter-parent 4.0.10）
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）

### 其它

- rules: 子模块 AGENTS.md 按规则源刷新


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - refactor: 统一作者署名为 itxinfei 并淡化课程定位描述 - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - feat(analytics): 官网接入 Cloudflare Web Analytics 双轨埋点 - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18） - docs: 补齐商业交付文档入库并放行 docs/paid - docs: 增加商业交付方案（在线可读版 + Word 版）并补 README 入口 - docs(readme): 心飞智投对齐心飞模板顶部版式并新增 ITXINFEI STOCK banner - chore: swagger starter 迁移 springdoc（springfox 内嵌源码删除，Docket bean 改 OpenAPI bean，版本提进 properties）
