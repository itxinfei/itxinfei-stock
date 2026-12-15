# 参与贡献

欢迎为 itxinfei-stock 提 Issue 和 Pull Request。

## 提交 Issue

- 说明问题场景、复现步骤、期望行为与实际行为。
- 缺陷请附环境信息（JDK、Spring Boot / Cloud Alibaba 版本、涉及的服务模块）。
- 技术选型或讲义内容的建议，请说明具体依据。

## 提交 Pull Request

1. Fork 仓库，从 `master` 切出功能分支，如 `feat/matching-engine`。
2. 代码风格与现有模块保持一致，公共组件放 common 模块。
3. 提交信息用中文，格式 `type: 简述`（type 取 feat / fix / refactor / docs / chore）。
4. PR 描述写清改了哪些模块、为什么改、怎么验证。

## 本地验证

```bash
mvn clean install
```

按 README「第 2 章 工程规范与环境搭建」配好环境，起注册中心 / 配置中心 / 网关后验证改动的链路能跑通再提交 PR。

## 约定

- 不提交包含真实账号、密钥、内网地址的配置。
- 版本变更以部署手册基线为准，不在 PR 里自行升降中间件版本。
