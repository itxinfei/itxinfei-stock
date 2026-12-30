<p align="center"><img src="docs/brand/banner.png" alt="心飞智投 · ITXINFEI STOCK" width="100%"/></p>

<h1 align="center">心飞智投 · itxinfei-stock</h1>

<p align="center">
  <b>对标 MT4/MT5 技术形态的金融交易平台教学工程：运营后台 · 风控大屏 · 交易端</b><br/>
  Spring Boot 4.0.10 · JDK 25 · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 · Nacos / Gateway / Sentinel / Seata / RocketMQ / gRPC · Apache-2.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-stock.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/screen/"><b>📊 风控大屏</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/trade/"><b>📈 交易端</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-stock.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/screen/"><b>📊 风控大屏</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/trade/"><b>📈 交易端</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-stock" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-stock" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-stock/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-stock/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-stock/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-stock/members"><img src="https://gitee.com/itxinfei/itxinfei-stock/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>在线演示为静态页面 mock，仅展示界面与交互，不连接真实行情、不产生真实交易与资金；入口访问码 <code>itxinfei</code>，演示账号 <code>admin / demo123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「快速启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞智投（itxinfei-stock）是一个**对标 MT4/MT5 技术形态的金融交易平台教学工程**，覆盖行情订阅、市价与委托下单、撤单撮合、仓位与资金管理、风控大屏与运营后台等模块。后端采用 Spring Cloud 微服务架构，拆分为 23 个 Maven 模块、11 个业务启动服务，使用 Nacos、Gateway、Sentinel、Seata、RocketMQ、gRPC、Netty 等组件；前端以 `docs/demo/` 静态演示为主，仓库不含独立 npm 前端工程。

| 维度 | 说明 |
| --- | --- |
| 定位 | 金融交易技术教学 / 二次开发骨架（行情、委托、撮合、仓位、资金、风控），**非真实交易平台** |
| 后端 | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，23 个 Maven 模块、11 个业务服务 |
| 中间件 | Nacos、Gateway、Sentinel、Seata、RocketMQ、gRPC、Netty、MySQL、Redis、Ceph、OAuth2 |
| 前端 | 无独立 npm 工程；`docs/demo/` 提供 admin / screen / trade 三端静态演示 |
| 开源 | Apache-2.0，可自由使用、修改与商用（但须遵守金融合规边界） |

> **合规红线**：本仓仅用于学习微服务与交易系统技术，**不接真实行情、不接真实资金，不构成证券、期货、外汇等交易平台或投资建议**。未经金融监管许可，不得用于真实交易、对外运营或撮合交易，详见「边界与限制」。

## 三条主线

1. **行情与交易主线**：行情服务 quote（10692）与行情代理 proxy（10693）负责行情订阅 / 转发，交易服务 deal（10695）与委托服务 pending（10697）处理市价 / 委托下单、撤单与撮合，gRPC 与 Netty 用于服务间与长连接通信。
2. **仓位资金与风控主线**：仓位服务 position（10698）与资金服务 finance（10699）管理持仓、账户与资金流水，风控大屏（docs/demo/screen）与 Sentinel / Seata 等组件支撑限流、分布式事务与风险监控。
3. **平台支撑主线**：网关 gateway（10680）统一入口，OAuth 认证 oauth（9999）与用户 user（10681）、运营后台 admin-user（10691）、定时任务 task（20899），以及 common / entity / starter / struct-proto 公共模块和多个 `*_demo` 技术验证模块。

## 关键数字

以下为 2026-12-19 对当前工作区的结构统计（非压测数据）：

- **后端结构**：根 POM 聚合 **23 个 Maven 模块**；约 **338 个 Java 文件**、**12 个启动类**（其中 11 个为业务服务，另 1 个为 `mybatis-generator` 代码生成器）、约 **6 个 Controller**（服务间以 gRPC / Feign 风格调用为主）。
- **版本与构建**：根 POM **继承 `spring-boot-starter-parent` 4.0.10**（`pom.xml` `<parent>` 实测）；Spring Boot **4.0.10**、Spring Cloud **2025.1.5**、`maven.compiler.source/target=25`、maven-compiler-plugin 3.14.1。
- **服务端口（bootstrap-dev.yml / application.yml 实测，dev profile）**：gateway **10680**、oauth **9999**、user **10681**、quote **10692**、proxy **10693**、admin-user **10691**、deal **10695**、pending **10697**、position **10698**、finance **10699**、task **20899**；uat / prd profile 端口不同（如 pending-prd 10696、多个 uat 为 10691），以各 `bootstrap-*.yml` 为准。
- **前端形态**：全仓 **0 个 package.json**，无独立前端工程；`docs/demo/` 含 **admin / screen / trade** 三端静态演示，`docs/screenshots/` 附 **4 张**截图，`docs/paid/` 附商业交付方案，`docs/brand/banner.png` 为项目 Banner。
- **数据脚本**：仓库**未随附 SQL 文件**（0 个 `.sql`），库表需按实体与部署文档自行准备。
- **CI**：`.github/workflows/ci.yml` 使用 `setup-java` **JDK 25** 执行 `mvn -B -DskipTests compile`（与当前版本一致）；另有 `deploy-cf-pages.yml` 部署演示站。
- **编译验证**：2026-12-19 在本机 JDK 25 环境执行 `mvn -DskipTests compile` **EXIT=0**（23 个模块全量编译通过）。
- **许可**：Apache-2.0（见 [LICENSE](LICENSE)）。

## 为什么选它

- **交易系统技术栈完整**：覆盖行情、委托、撮合、仓位、资金、风控、认证、网关与定时任务，模块划分贴近交易类微服务的常见拆分，适合学习与二次开发。
- **微服务组件丰富**：Nacos、Spring Cloud Gateway、Sentinel、Seata、RocketMQ、gRPC、Netty、OAuth2、Ceph、HATEOAS 等组合，便于研究高并发交易链路与分布式一致性。
- **三端演示便于沟通**：运营后台、风控大屏、交易端均有静态演示站，访问码 + 演示账号即可快速理解产品形态。
- **现代版本基线**：Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5，CI 已同步 JDK 25 编译。
- **可商用开源（受合规约束）**：Apache-2.0 协议允许自由使用、修改与商用，但金融交易相关商用必须先解决牌照、行情授权、资金合规与安全责任，见「边界与限制」。

## 界面预览

仓库自带截图位于 [docs/screenshots/](docs/screenshots/)（共 4 张，文件名以仓库实际文件为准），覆盖运营后台、风控大屏与交易端等界面。

在线静态演示（访问码 `itxinfei`，`admin / demo123456`）：

- [运营后台（GitHub Pages）](https://itxinfei-stock.pages.dev/demo/admin/) · [Cloudflare 镜像](https://itxinfei-stock.pages.dev/demo/admin/)
- [风控大屏（GitHub Pages）](https://itxinfei-stock.pages.dev/demo/screen/) · [Cloudflare 镜像](https://itxinfei-stock.pages.dev/demo/screen/)
- [交易端（GitHub Pages）](https://itxinfei-stock.pages.dev/demo/trade/) · [Cloudflare 镜像](https://itxinfei-stock.pages.dev/demo/trade/)

> 在线演示为静态 mock，不连接真实行情与交易后端、不产生订单与资金变动；完整功能以本地启动的微服务为准。

## 系统架构

后端按领域拆分为 23 个 Maven 模块，前端以静态演示为主，演示站为纯静态页面。

```text
itxinfei-stock/
├── pom.xml                                  继承 spring-boot-starter-parent 4.0.10（SC 2025.1.5 / JDK 25）
├── itxinfei-stock-gateway/                  API 网关（10680，BullsStockGatewayApplication）
├── itxinfei-stock-oauth/                    认证授权（9999，TradeAuthApplication）
├── itxinfei-stock-user/                     用户服务（10681）
├── itxinfei-stock-admin-user/               运营后台后端（10691）
├── itxinfei-stock-quote/                    行情服务（10692）
├── itxinfei-stock-proxy/                    行情代理（10693）
├── itxinfei-stock-deal/                     交易 / 撮合服务（10695）
├── itxinfei-stock-pending/                  委托 / 挂单服务（10697）
├── itxinfei-stock-position/                 仓位服务（10698）
├── itxinfei-stock-finance/                  资金服务（10699）
├── itxinfei-stock-task/                     定时任务（20899）
├── itxinfei-stock-common/ entity/ starter/ struct-proto/  公共、实体、启动器与 gRPC Proto
├── mybatis-generator/                       代码生成器（非业务服务）
├── cat-demo/ hateoas-demo/ grpc-demo/ seata-demo/ nacos-demo/ ceph-demo/ netty-demo/  技术验证模块
├── docs/                                    demo(admin/screen/trade)、screenshots、paid、brand
└── .github/workflows/                       ci.yml（JDK25 编译）+ deploy-cf-pages.yml
```

- **请求链路**：客户端经 `gateway`（10680）统一入口，由 `oauth`（9999）完成认证，再路由到 user、quote、deal、position、finance 等服务；服务间通过 gRPC / Spring Cloud 体系调用，Nacos 负责注册配置。
- **交易链路（教学实现）**：行情由 quote / proxy 提供，委托进入 pending，成交与撮合在 deal，成交结果驱动 position 持仓与 finance 资金变动；RocketMQ 用于异步消息，Seata 用于分布式事务，Sentinel 用于限流熔断。
- **配置与 profile**：各服务使用 `bootstrap-dev.yml` / `bootstrap-uat.yml` / `bootstrap-prd.yml` 区分环境，端口与 Nacos 地址随 profile 变化；生产部署必须替换示例地址、凭据与密钥。
- **演示部署**：`docs/demo/` 为纯静态站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages。

## 技术栈

| 类别 | 选型（以根 POM 与各模块 pom.xml 实际声明为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**（根 POM 继承 `spring-boot-starter-parent` 4.0.10）、JDK **25**、Spring Cloud **2025.1.5**、Spring Cloud Alibaba **2025.1.0.0** |
| 注册 / 网关 / 容错 | Nacos、Spring Cloud Gateway、Sentinel |
| 分布式事务 / 消息 | Seata、RocketMQ |
| 通信 | gRPC（struct-proto + grpc-demo）、Netty（行情长连接相关） |
| 持久层 | MyBatis-Plus、MySQL、Redis |
| 认证 / 存储 | OAuth2、Ceph（对象存储，ceph-demo）、HATEOAS |
| 前端 | 无独立 npm 工程；`docs/demo/` 为静态 HTML / JS mock 演示 |
| 演示与部署 | GitHub Pages + Cloudflare Pages、GitHub Actions CI（JDK 25） |

> 说明：本仓根 POM 继承 `spring-boot-starter-parent:4.0.10`（`<relativePath/>` 空标签），Boot 版本与插件管理由 parent 托管；具体依赖版本以各模块 `pom.xml` 为准，本 README 的结构数字为 2026-12-19 工作区实测。

## 快速启动

### 1. 准备中间件与数据库

按各服务配置准备 MySQL、Redis、Nacos、RocketMQ、Seata、Sentinel，以及按需的 Ceph、gRPC / Netty 相关组件。仓库**未随附 SQL 脚本**，需依据实体、Mapper 与部署文档自行创建库表并初始化基础数据。

### 2. 编译后端（JDK 25、Maven 3.9+）

```bash
mvn -f pom.xml -DskipTests compile
```

2026-12-19 本机 JDK 25 环境全量编译 **EXIT=0**。随后按「基础设施 → Nacos → gateway / oauth → user / quote / proxy → deal / pending / position / finance → admin-user / task」的顺序启动各业务启动类；dev 端口参考「关键数字」实测表，uat / prd 以对应 profile 配置为准。

### 3. 前端与演示

仓库不含可构建的 npm 前端工程；运营后台、风控大屏与交易端以 `docs/demo/` 静态演示为准。在线访问 [GitHub Pages 演示站](https://itxinfei-stock.pages.dev/) 或 [Cloudflare 镜像](https://itxinfei-stock.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 查看三端静态演示；在线页面不连接真实后端。

### 4. 部署参考

仓内 `*_demo` 模块（cat、hateoas、grpc、seata、nacos、ceph、netty）为单项技术验证，不属于主交易链路；完整微服务编排、配置中心与中间件部署请结合实际部署手册与运行环境，本仓不内置生产级全量 Compose。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei-stock.pages.dev/) · [Cloudflare 镜像](https://itxinfei-stock.pages.dev/)
- [docs/demo/](docs/demo/)：admin / screen / trade 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：界面截图；[docs/paid/](docs/paid/)：商业交付说明。
- [README.en.md](README.en.md)：English README。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-stock) · [GitHub](https://github.com/itxinfei/itxinfei-stock) · [Releases](https://gitee.com/itxinfei/itxinfei-stock/releases)。

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **尚未核实**：二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界与限制

- **教学 / 模拟交易定位，非真实金融平台**：本仓仅用于学习微服务、行情、撮合、仓位与风控技术，**不接真实行情源、不接真实资金，不构成证券、期货、外汇、加密资产等交易平台、投资建议或金融服务**；「对标 MT4/MT5」仅指技术形态参考，不代表与任何真实交易软件存在关联或兼容承诺。
- **金融合规红线**：在中华人民共和国境内，证券、期货、外汇等交易须由持牌金融机构依法开展；未经许可搭建、运营交易平台或组织撮合交易，可能涉嫌非法经营、非法证券期货活动等法律风险。本项目不得用于真实交易、对外运营、资金募集或任何违规金融活动。
- **教学实现不保证正确性**：行情、撮合、仓位、资金、风控与对账均为教学级实现，可能存在逻辑缺陷，不保证数据一致性、资金安全、性能或可用性；生产级交易系统需要持牌资质、合规行情授权、严格风控、清算对账、审计留痕、安全加固与容灾备份。
- **仓库未随附 SQL 与前端工程**：当前 0 个 `.sql` 文件、0 个 `package.json`，库表与可运行前端需自行准备；`docs/demo/` 仅为静态 mock，不连接后端。
- **配置与凭据**：各 profile 中的 Nacos、数据库、中间件与 OAuth 示例配置仅用于开发演示，生产必须替换为自有地址、强密码与密钥管理，并使用配置加密与最小权限。
- **演示站为静态 mock**：`docs/demo/` 三端仅展示界面与交互，不产生订单、持仓或资金变动。
- **无 SLA 承诺**：项目按 Apache-2.0 协议「原样」提供，不附带可用性、性能、资金安全或合规保证；任何商用与金融相关交付须先完成法律与资质评估。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由使用、修改与商用，但**商用前必须自行确认金融合规、行情授权与资金安全责任**。
- 若需要在开源版基础上提供**交易系统技术咨询、微服务定制、风控 / 撮合模块开发、部署实施或教学培训**，可参考商业交付方案：
  - [在线查看方案](docs/paid/商业交付方案-stock.md)　·　[下载 Word 版](docs/paid/商业交付方案-stock.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)（金融类项目请先说明合规资质与使用场景）

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 微信公众号「心飞为你飞」可在官网与演示站中扫码关注（本仓 `docs/` 未随附公众号二维码图片）。

## 常见问题（FAQ）

**1. 服务端口分别是多少？**
dev profile 下：gateway 10680、oauth 9999、user 10681、quote 10692、proxy 10693、admin-user 10691、deal 10695、pending 10697、position 10698、finance 10699、task 20899；uat / prd profile 端口不同，以各 `bootstrap-*.yml` 与启动日志为准。

**2. 为什么没有前端工程和 SQL 脚本？**
本仓聚焦后端微服务与交易链路教学，前端仅提供 `docs/demo/` 静态演示（无 package.json），且未随附 `.sql`；可运行前端与库表需基于实体、Mapper 与部署文档自行开发 / 初始化。

**3. 可以直接用于真实股票、期货或外汇交易吗？**
不可以。本仓是教学模拟工程，不接真实行情与资金，也不具备金融牌照；真实证券、期货、外汇交易必须通过持牌机构与合规通道，未经许可运营交易平台存在严重法律风险。

**4. 根 POM 继承了 spring-boot-starter-parent 吗？**
继承。根 POM 通过 `<parent>` 引入 `spring-boot-starter-parent:4.0.10` 且 `<relativePath/>` 为空标签（从本机仓库解析），Boot 版本与插件管理由 parent 托管；Cloud / Alibaba / JDK 25 等版本在根 POM 属性中显式声明。

**5. 行情和撮合是真实的吗？**
不是。行情为示例 / 模拟数据，撮合、仓位与资金均为教学实现，不保证正确性与资金安全，也不连接任何真实交易所或行情源。

**6. 在线演示怎么进？**
访问 [GitHub Pages](https://itxinfei-stock.pages.dev/) 或 [Cloudflare 镜像](https://itxinfei-stock.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 查看三端静态演示；在线页面不连接真实后端。

**7. 如何编译验证后端？**
在仓库根目录执行 `mvn -DskipTests compile`，2026-12-19 本机 JDK 25 环境验证 EXIT=0；GitHub Actions 的 CI 同样使用 JDK 25 编译，实际状态以 Actions 运行为准。

**8. `*_demo` 模块是主业务吗？**
不是。cat、hateoas、grpc、seata、nacos、ceph、netty 等 `*_demo` 模块是单项技术验证，用于学习对应组件用法，不属于主交易链路，可按需编译或忽略。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [AGENTS.md](AGENTS.md)：仓库结构与协作约定；
- [CLAUDE.md](CLAUDE.md)：AI 协作与构建约定；
- [README.en.md](README.en.md)：English README。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交前请确保后端 `mvn -DskipTests compile` 通过，并避免提交 `target/` 等构建产物；涉及行情、交易、资金的改动须附带说明与测试，不得引入真实资金或未经授权的行情源。