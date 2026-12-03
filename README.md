<div align="center">

# **省钱兄JAVA青企码三端开源系统（JAVA + Uni-app + Vue2）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.1.8-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-2.5-42b883.svg)](docs/管理端-功能说明.md)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](user/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄JAVA青企码三端开源系统**是一套青年企业协会的企业展示、活动报名与资讯系统，采用前后端分离架构，服务端、管理端、用户端全套代码开源。用户端应用名和登录页写的是「靑企码」，管理端窗口标题是「码兄青年企业协会系统」。

服务端基于 **Spring Boot 2.1.8**（**Java 8**）构建，工程名 `qingqima`，负责接口、数据库，以及支付、短信、文件上传等外部能力。启动类是 `com.sqx.SqxApplication`。控制台出现「青企码项目启动成功」即表示起来了。
管理端基于 **Vue 2.5** 与 **Element UI** 开发。工作人员在电脑浏览器里审核企业、配置首页、处理用户和活动资讯，并填写微信、支付宝、短信参数。
用户端基于 **uni-app**（Vue 2）开发，覆盖 H5 与微信小程序。底部四个栏目是 **首页**、**活动**、**资讯**、**我的**。用户按城市查看已审核企业，可以搜索商户名称，在列表和地图之间切换；登录后可以看企业详情、报名活动、阅读资讯。

本仓库为服务端、管理端、用户端全套源码。线上 H5 是 [https://qqm.xianmxkj.com](https://qqm.xianmxkj.com)，页面标题为「靑企码」。用户端接口写在 [`user/common/config.js`](user/common/config.js)，当前指向 `https://qqm.xianmxkj.com/sqx_fast`。管理端开发代理写在 [`admin/config/index.js`](admin/config/index.js)，当前指向 `https://qqmadmin.xianmxkj.com/sqx_fast/`。

- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **产品官网**：[https://www.xiansqx.cn](https://www.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-qingqima.git](https://gitee.com/maxiaodong1996/sqx-qingqima.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-qingqima.git](https://github.com/yuyang7816/sqx-qingqima.git)

## **2. 移动端界面预览**

截图来自本项目线上 H5（`https://qqm.xianmxkj.com`），按 390×640 手机视口截取。底部栏目是 **首页**、**活动**、**资讯**、**我的**。首页当时还没选城市，搜索框提示「请输入商户名称」，旁边是「地图」，企业列表是空的，中间显示「暂无内容」。活动页搜索框是「搜索活动」，资讯页搜索框是「搜索资讯」，这两页当时也没有列表数据。我的页是未登录时打开的页面，昵称是「游客」。登录页是同一站点当时打开的真实页面，按钮是「手机号登录」。

<div align="center">

| 首页 | 活动 | 资讯 | 我的 | 登录 |
| :---: | :---: | :---: | :---: | :---: |
| <img src="https://tu.mianyazuju.com/20261127/a8a3ce2c1b8048a2b0cb50424542f1b5.png" width="160" alt="首页" /> | <img src="https://tu.mianyazuju.com/20261127/4f9bacef792b49b0b57498c921174cf6.png" width="160" alt="活动" /> | <img src="https://tu.mianyazuju.com/20261127/4d651de00ba14a00a12896086ae49a54.png" width="160" alt="资讯" /> | <img src="https://tu.mianyazuju.com/20261127/f492b1e1b5e1446e90a963f3de54c55a.png" width="160" alt="我的" /> | <img src="https://tu.mianyazuju.com/20261127/e507a8e2aeed4c568f90231c1d2da4f9.png" width="160" alt="登录" /> |

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 要登录本机数据、审核企业，需要服务端已经启动。只想先看用户端界面时，线上 H5 [https://qqm.xianmxkj.com](https://qqm.xianmxkj.com) 已经可以直接打开。

**说明：** 仓库里的管理端**不包含**可直接运行的 `node_modules`。克隆或下载后，在 **`admin`** 目录下**必须先执行一次** `npm install`，再启动开发命令。用户端用 HBuilderX 打开 `user` 目录运行，不要在 `user` 目录执行 `npm run dev`。更细的点击步骤见 [docs](docs/服务端-运行教程.md)。

### **4.1 服务端**

安装 **JDK 8**、**Maven**、**MySQL**（5.7 或 8.0，字符集 `utf8mb4`）。新建数据库 `qingqima`，导入 [`server/db/qqm.sql`](server/db/qqm.sql)。这一份脚本里已经包含企业、用户、活动、资讯、菜单等表和初始数据，但不会自动建库。

[`server/src/main/resources/application.yml`](server/src/main/resources/application.yml) 里 `spring.profiles.active` 当前是 **`prod`**，实际连库读的是 [`application-prod.yml`](server/src/main/resources/application-prod.yml)。把其中的地址、`username`、`password` 改成你自己的 MySQL。库名如果不用 `qingqima`，这里的库名要一起改。启动前请改成你自己的库，不要沿用文件里的账号。

Redis **默认关闭**。`application.yml` 里 `spring.redis.open` 和 `sqx.redis.open` 都是 `false`，不启 Redis 也能启动。只有你把这两处改成 `true`，才需要本机 Redis。

在 `server` 目录用 Maven 启动，或用 IDEA 运行启动类 `com.sqx.SqxApplication`。默认 **端口 8177**，上下文路径 **`/sqx_fast`**。控制台出现「青企码项目启动成功」即表示起来了。接口文档为 `http://127.0.0.1:8177/sqx_fast/swagger-ui.html`。

导入脚本后的管理端账号是 `admin`，密码是 `123456`。这是后台登录账号，不是 MySQL 的 root 密码。

更完整的模块说明见 [服务端功能说明](docs/服务端-功能说明.md)。

### **4.2 管理端**

安装 **Node.js 18.13** 或更高版本。进入 `admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd admin
npm install
npm run dev
```

开发服务端口是 **8001**。浏览器打开 `http://127.0.0.1:8001`，窗口标题为「码兄青年企业协会系统」。

本机联调时，把 [`admin/config/index.js`](admin/config/index.js) 里 `proxyTable` 的 `/sqx_fast` `target` 改成 `http://127.0.0.1:8177/sqx_fast/`。仓库里现在写的是线上地址 `https://qqmadmin.xianmxkj.com/sqx_fast/`，不改的话，本地页面连的仍是线上接口。`pathRewrite` 会去掉路径里的 `/sqx_fast`，`target` 末尾要保留 `/sqx_fast/`。只有你把服务端端口改掉，才需要改这个地址。页面技术是 **Vue 2.5.16**、**Element UI 2.8.2**、**Webpack 4**。

菜单和按钮说明见 [管理端功能说明](docs/管理端-功能说明.md)，安装与登录排查见 [管理端运行教程](docs/管理端-运行教程.md)。

### **4.3 用户端**

安装 **HBuilderX**。用「文件 → 打开目录」选中 **`user`** 这一层（里面能看到 `pages.json`、`manifest.json`），不要选整个三端根目录。然后「运行 → 运行到浏览器」。

`user` 目录不能用 `npm run dev` 启动。

浏览器打开后，顶部标题是「靑企码」，底部应能看到 **首页、活动、资讯、我的**。

接口地址在 [`user/common/config.js`](user/common/config.js)。当前指向线上：

- 接口：`https://qqm.xianmxkj.com/sqx_fast`

要连本机服务端时，把 `ROOTPATH` 和 `ROOTPATH1` 都改成 `http://127.0.0.1:8177/sqx_fast`。文件里留有注释掉的局域网地址，改的时候两处一起改，避免一个走线上、一个走本机。

界面组件是 **uView UI 2.0.36**。四个底部栏目的用法见 [用户端功能说明](docs/用户端-功能说明.md)，运行步骤见 [用户端运行教程](docs/用户端-运行教程.md)。

微信小程序需安装微信开发者工具，并在 `manifest.json` 里换成你自己的小程序 AppId。

## **5. 文档**

| 文档 | 内容 |
|---|---|
| [服务端运行教程](docs/服务端-运行教程.md) | 安装 JDK、建库、导入脚本、改配置、怎样算启动成功 |
| [管理端运行教程](docs/管理端-运行教程.md) | 安装 Node、把代理改到本机、`npm run dev`、登录后台 |
| [用户端运行教程](docs/用户端-运行教程.md) | 用 HBuilderX 打开 `user`，切换线上或本机接口 |
| [服务端功能说明](docs/服务端-功能说明.md) | 端口、登录方式、企业、活动、资讯、消息各自做什么 |
| [管理端功能说明](docs/管理端-功能说明.md) | 左侧菜单、企业审核、用户、活动资讯、装修每个页面能做什么 |
| [用户端功能说明](docs/用户端-功能说明.md) | 四个底部栏目、找企业、活动报名、资讯和我的 |

## **6. 目录结构**

```text
.
├── server/                  服务端。Spring Boot，启动类 com.sqx.SqxApplication
│   ├── db/
│   │   └── qqm.sql
│   └── src/main/
│       ├── java/com/sqx/   启动类与业务模块（企业、用户、活动、资讯、消息等）
│       └── resources/      application.yml、application-prod.yml
├── admin/                   管理端。Vue 2 + Element UI + Webpack，开发端口 8001
├── user/                    用户端。uni-app，应用名「靑企码」
├── docs/                    三端运行教程和功能说明，移动端预览图在 docs/images
├── LICENSE
└── README.md
```

## **7. 核心特性与技术栈**

### **7.1 产品能力**

**用户端**

- **首页**：选城市，搜索商户名称，按区县和服务类型筛选企业。可以在列表和地图之间切换。卡片展示封面、企业名称、总负责人、联系电话和地址。点进企业详情需要先登录。
- **企业详情**：看企业简介、地址，以及岗位联系人和电话。可以打开地图导航。
- **活动**：搜索活动，看轮播和活动列表。点进详情需要登录。详情里能看到活动时间、已报名人数和活动内容，并提交姓名、电话报名。
- **资讯**：搜索资讯，按分类查看文章列表和轮播，点进资讯详情。
- **我的**：未登录时显示游客、会员信息管理，以及我的报名、邀请好友、联系客服、意见反馈、设置中心。登录后显示自己的头像、昵称和企业名称。右上角铃铛进入消息中心。
- **会员信息**：填写企业名称、总负责人、联系电话、服务类型、地址、企业介绍、联系人和封面图，提交后等待审核。
- **登录**：浏览器里页面写着「欢迎使用靑企码系统」，按钮是「手机号登录」，并勾选《隐私政策》和《用户服务协议》。微信小程序里可以走手机号授权登录。

**管理端**

- **用户与企业**：用户中心、企业管理。企业资料审核通过后，才会出现在用户端首页。
- **内容**：首页装修、活动管理、报名列表、资讯管理、资讯分类。
- **消息**：消息中心、注销信息。微信、支付宝、短信参数在系统配置里填写。
- **系统**：数据中心、管理员列表、角色管理、菜单管理。数字来自自己的数据库。数据中心标题是「数据概览」，能看到用户和公司相关统计。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端。按 `pom.xml` 使用 JDK 8 |
| 框架 | **Spring Boot** | **2.1.8** | 提供接口，端口 `8177`，路径 `/sqx_fast` |
| 构建 | **Maven** | 3.6 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 5.7 或 8.0 | 业务数据。库名 `qingqima`，脚本是 `db/qqm.sql` |
| 数据库访问 | **MyBatis-Plus** | 3.2.0 | 读写表 |
| 连接池 | **Druid** | 1.1.13 | 管理数据库连接 |
| 缓存 | **Redis** | 可选 | 配置里默认关闭。改成开启后才连接本机 Redis |
| 管理端登录 | **Apache Shiro** | 1.4.0 | 后台账号、角色、菜单权限，登录页带图片验证码 |
| 用户端登录 | **JWT** | 请求头 `token` | 用户登录后的凭证，配置在 `application.yml` |
| 接口文档 | **Swagger** | 2.7.0 | 浏览器打开 `swagger-ui.html` 查看接口 |
| 对象存储 | **阿里云 OSS**、**七牛** | OSS SDK 3.4.0 | 可选。密钥在系统配置或云存储配置里填写 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18.13 及以上 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | 2.5.16 | 后台每一个页面 |
| 构建 | **Webpack** | 4.47 | 开发时热更新，默认端口 `8001` |
| 界面组件 | **Element UI** | 2.8.2 | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | 3.0.1 | 登录页和各业务页的地址 |
| 状态 | **Vuex** | 3.0.1 | 记住登录状态 |
| 请求 | **Axios** | 0.17.1 | 把操作发给服务端 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app**（Vue 2） | Vue 2 | 同一套页面可运行到浏览器、微信小程序 |
| 开发工具 | **HBuilderX** | 正式版 | 打开 `user` 目录，运行到 Chrome 或微信开发者工具 |
| 界面组件 | **uView UI** | 2.0.36 | 按钮、输入框、导航栏、弹窗 |
| 应用名 | 靑企码 | 见 `manifest.json` | 底部栏目：首页、活动、资讯、我的 |
| 微信小程序 | 微信开发者工具 | 可选 | 要自己的小程序 AppId 才能真机预览 |

## **8. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付宝等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
