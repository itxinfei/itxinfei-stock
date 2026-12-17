<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI STOCK" width="100%"/></p>

<h1 align="center">ITXINFEI STOCK</h1>

<p align="center">
  <b>A course-grade financial trading platform benchmarked against MT4/MT5: admin console, risk-control screen and trading client, covering quote subscription, market/limit orders, cancellation and matching, positions and funds</b><br/>
  23 Maven modules, 11 boot services · Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 · Nacos / Gateway / Sentinel / Seata / RocketMQ / gRPC
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-stock/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-stock/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-stock/demo/screen/"><b>📊 Risk screen demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-stock/demo/trade/"><b>📈 Trading demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-stock.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/screen/"><b>📊 Risk screen demo</b></a> ·
  <a href="https://itxinfei-stock.pages.dev/demo/trade/"><b>📈 Trading demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-stock" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-stock" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-stock/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos use static mock data and do not connect to a real backend. Access code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); demo account <code>admin / demo123456</code> is prefilled — just click “Sign in”. To run the full backend locally, follow “Quick start” and Chapter 2 of the Chinese README. GitHub Pages is the backup mirror.</sub></p>

---

## Overview

ITXINFEI STOCK (心飞智投) is a microservice teaching project for a derivatives trading platform covering **forex, precious metals, futures and equities**. It is benchmarked against MT4/MT5, follows the FIX protocol, and walks through registration, trading-account opening, quote subscription and display, market orders, limit orders, cancellation and auction matching.

The repository keeps the full Chinese course text (Chapter 1: project introduction, business background, requirements, architecture and technology comparison; Chapter 2: engineering conventions and environment setup) below the top section of [README.md](README.md).

## Key numbers

- **4 product classes**: forex, precious metals, futures, equities; benchmarked against **MT4 / MT5**, following **FIX**.
- **6+ core business flows**: registration, account opening, quote subscription, market order, limit order, cancellation and matching.
- **23 Maven modules** in the root reactor (15 `itxinfei-stock-*` business modules, `mybatis-generator`, and 7 technology demos: cat / hateoas / grpc / seata / nacos / ceph / netty).
- **338 Java files**, **11 boot application classes**, **3 static demo clients** (admin / risk screen / trade).

## Tech stack

Root POM baseline: **Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / Seata 2.6.0**.

| Layer | Selection (aggregated from module poms) |
| --- | --- |
| Registry / config | Nacos Discovery + Nacos Config |
| Gateway | Spring Cloud Gateway (WebFlux, `itxinfei-stock-gateway`) |
| Circuit breaking | Sentinel (`spring-cloud-starter-alibaba-sentinel` + Nacos datasource) |
| Distributed transactions | Seata (`seata-all`, with `seata-demo`) |
| Messaging | RocketMQ + Spring Cloud Stream (`spring-cloud-starter-stream-rocketmq`) |
| Security | Spring Security OAuth2 (resource server + `itxinfei-stock-oauth`) |
| Persistence | MyBatis-Plus + MyBatis + MySQL + Druid |
| Cache / session | Redis (spring-boot-starter-data-redis) + Spring Session + Spring Integration Redis |
| High-performance comms | gRPC + Protobuf (`itxinfei-stock-struct-proto` / `starter-grpc`), Netty (`netty-demo`) |
| Distributed storage | Ceph (`starter-ceph` / `ceph-demo`) |
| Scheduling | XXL-Job (`itxinfei-stock-task`) |
| API docs | springdoc-openapi (WebMVC / WebFlux UI, migrated from springfox) |
| Observability | Spring Boot Actuator; CAT is a course-design tracing option (not declared in poms) |

> Chapter 2 “Environment setup” preserves the original course handout. Versions such as Spring Boot 2.1.6 / JDK 8 / Nacos 1.0.1 / SCA 2.1.1 there are the versions used at teaching time; **the actual build follows the root `pom.xml` (4.0.10 / JDK 25 / Cloud 2025.1.5 / SCA 2025.1.0.0)**.

## Quick start

The backend is a multi-module Maven project. Build from the repository root, then start Nacos / MySQL / Redis / RocketMQ / Seata as required, launch the gateway and the business services in dependency order:

```bash
mvn clean install    # build all modules from the root (JDK / Maven versions per root pom)
# start registry/config (Nacos), gateway, then the business services
```

Module layout and environment setup are detailed in Chapter 2 of the Chinese README.

## Screenshots

The screenshots below are real captures of the bundled static demo site (`docs/demo/`, mock data, no real backend), taken on 2026-12-15 in Chrome, unmodified.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · trading overview" width="100%">
</div>

<p align="center"><sub>Admin console · trading overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · orders and fills" width="100%">
</div>

<p align="center"><sub>Admin console · orders and fills</sub></p>

<div align="center">
<img src="docs/screenshots/demo-screen-01.png" alt="Risk screen · risk overview" width="100%">
</div>

<p align="center"><sub>Risk screen · risk overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-screen-02.png" alt="Risk screen · risk events" width="100%">
</div>

<p align="center"><sub>Risk screen · risk events</sub></p>

## Boundaries

- This is a course-learning / technology-selection handout project. `docs/demo/` provides three static mock clients (admin / screen / trade, access code `itxinfei`); it has not undergone production load testing or a security audit.
- Technology comparisons and selection cases are for teaching. Before connecting real trading, complete compliance, risk-control and fund-safety validation yourself.

## License

Apache License 2.0 — see [LICENSE](LICENSE).

## Contact

Part of the ITXINFEI project family, maintained and iterated continuously. Questions are welcome:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="wechat-qr.jpg" alt="ITXINFEI WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
