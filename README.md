# 公益物资与捐赠申请管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/1625) · [GitHub](https://github.com/ouyangxiaobai/charity-materials-boot) · [Gitee](https://gitee.com/asdfasdasdfe/charity-materials-boot)

平台维护物资、商品、捐赠申请和订单。申请流程位于 DonationApplicationController，物资与商品由 MaterialController、GoodsController 管理。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 后台登录

![后台登录](docs/1.png)

### 资料维护

![资料维护](docs/2.png)

### 记录列表

![记录列表](docs/3.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 8 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE charitable CHARACTER SET utf8mb4;
USE charitable;
SOURCE schema.sql;
~~~

## 部署应用

编辑 [数据源](src/main/resources/application.yml)。原支付参数已移除，支付客户端仅读取 PAY_SANDBOX_URL、PAY_APP_ID、PAY_PRIVATE_KEY 和 PAY_PUBLIC_KEY。请使用自有沙箱配置，缺少配置可能导致客户端初始化失败。使用 JDK 8 和 Maven，在项目根目录运行 `mvn spring-boot:run`。 默认地址为 http://localhost:8888/charitable/index.html ，后台入口为 adminLogin.html。

请勿将本机数据库口令提交到仓库。

## 功能检查

用虚构资料新增物资并提交一份测试申请，核对后台状态。只做本地流程演示，不接收真实捐赠或发起支付。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
