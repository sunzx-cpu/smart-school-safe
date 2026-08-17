

# 智慧校园安全报警系统

## 项目简介

智慧校园安全报警系统是一个基于现代 Web 技术与移动端开发的综合校园安全解决方案。该系统旨在通过数字化手段提升校园安全管理效率，实现区域监控、异常上报、通知公告以及用户管理的一体化功能。系统采用前后端分离架构，后端基于 Spring Boot + MybatisPlus 构建，提供稳定高效的 API 服务；前端（后台管理）采用 Vue3 + Element Plus 构建，用户界面友好；移动端采用 uni-app 框架开发，可同时运行于微信小程序等平台。

## 功能特点

### 一、后台管理系统

1.  **区域管理**：支持校园区域的添加、编辑、删除和查询，每个区域包含位置信息、经纬度及对应的二维码，便于标识和管理。
2.  **异常记录管理**：集中展示所有用户上报的安全异常记录，包括现场位置、描述、图片等信息，支持查询和导出。
3.  **用户管理**：完整的 RBAC 用户权限体系，支持用户账号管理、角色分配、数据权限控制。
4.  **公告通知**：发布校园安全公告和实时通知，支持图文混排，内容通过 WebSocket 实时推送至小程序端。
5.  **系统监控**：包含登录日志、操作日志、服务监控（CPU、内存、磁盘）以及缓存监控等功能，保障系统稳定运行。

### 二、移动端小程序

1.  **登录/注册**：支持用户通过手机号注册账户并登录系统。
2.  **地图展示**：在地图上直观展示校园各个安全区域，点击区域标记可查看详情及二维码。
3.  **异常上报**：用户发现异常情况时，可通过扫描区域二维码快速填写上报信息（位置自动关联、标题、描述、上传图片）。
4.  **通知查看**：实时接收并查看系统下发的安全通知公告。
5.  **个人中心**：查看历史上报记录、修改个人密码、管理个人信息。

## 技术栈

*   **后端框架**：Spring Boot 2.7 / RuoYi Framework
*   **数据库访问**：Mybatis-Plus
*   **数据库**：MySQL 5.7+
*   **缓存**：Redis
*   **前端框架**：Vue3 + Element Plus + Vite
*   **移动端框架**：uni-app (Vue 2)
*   **API 文档**：Swagger + Knife4j
*   **安全认证**：JWT (JSON Web Token) + Spring Security
*   **WebSocket**：用于实时消息推送

## 项目结构

```
smart-school-safe/
├── smart-school-safe-boot/                # 后端核心项目 (Spring Boot)
│   ├── smart-school-safe-admin/           # 后台管理模块 (启动入口、Controller、配置)
│   ├── smart-school-safe-common/          # 公共模块 (工具类、常量、注解、异常处理)
│   ├── smart-school-safe-framework/       # 框架模块 (Security、WebSocket、AOP、配置)
│   ├── smart-school-safe-generator/       # 代码生成器模块
│   ├── smart-school-safe-system/          # 业务模块 (Domain、Service、Mapper)
│   └── sql/                               # 数据库脚本文件
│       └── smart_school_safe_db.sql
│
└── smart-school-safe-mp/                  # 移动端小程序项目 (uni-app)
    ├── api/                               # 接口封装
    ├── components/                        # 自定义组件
    ├── pages/                             # 页面视图 (index, map, records, login, center)
    ├── static/                            # 静态资源
    └── store/                             # Vuex 状态管理
```

## 快速开始

### 环境准备

在运行项目前，请确保以下环境已安装配置：

*   **JDK**：版本建议 1.8 或 11+
*   **Maven**：版本建议 3.0+
*   **Redis**：版本建议 5.0+
*   **MySQL**：版本建议 5.7+
*   **Node.js**：版本建议 14+ (用于前端构建，若需独立运行)
*   **微信开发者工具**：用于小程序预览和调试

### 1. 数据库初始化

创建数据库 `smart_school_safe`，然后导入项目目录下的 SQL 脚本：

```bash
# 进入 sql 目录
mysql -u root -p smart_school_safe < smart_school_safe_db.sql
```

### 2. 后端配置与启动

1.  **配置修改**：编辑 `smart-school-safe-boot/smart-school-safe-admin/src/main/resources/application-druid.yml`，修改数据库连接信息（URL、用户名、密码）和 Redis 连接信息。
2.  **编译运行**：
    ```bash
    cd smart-school-safe-boot
    mvn clean install
    cd smart-school-safe-admin
    mvn spring-boot:run
    ```
    *   访问地址：`http://localhost:8080`
    *   API 文档：`http://localhost:8080/doc.html`

### 3. 小程序端运行

1.  **安装依赖**：
    ```bash
    cd smart-school-safe-mp
    npm install
    ```
2.  **运行预览**：
    使用 HBuilderX 打开 `smart-school-safe-mp` 目录，选择“运行” -> “运行到小程序模拟器” 或 “运行到手机或模拟器”。

## 在线体验

*   **后台管理账号**：`admin` / `admin123`
*   **API 基础路径**：`/app/api` (在 `ApiController` 中定义)

## 许可证

本项目基于 RuoYi 框架，遵循 MIT 开源协议。