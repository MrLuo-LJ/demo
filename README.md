# 数据运营可视化大屏

Vue 3 + Vite + Three.js + ECharts + Element Plus 前端，Spring Boot 后端。

## 启动

- 前端：`cd frontend && npm install && npm run dev`（默认 http://localhost:5173）
- 后端：使用 JDK 17、Maven 和 MySQL，在 `backend` 目录运行 `mvn spring-boot:run`（默认 http://localhost:8080）
- 数据库：后端连接已有 MySQL 数据库，不会自动建库或写入演示数据。通过 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD` 配置连接信息；默认表映射为 `dashboard_metric`（字段：`id`、`label`、`value`、`note`、`sort_order`）。
- 用户表：执行 `backend/db/mysql/sys_user.sql` 创建用户表。密码字段仅保存 BCrypt 哈希；创建用户前用 `new BCryptPasswordEncoder().encode("你的密码")` 生成哈希，再将结果写入 `password_hash`。
- JWT：本地开发可使用配置中的默认密钥；部署时必须设置 `JWT_SECRET` 为独立的随机密钥（UTF-8 至少 32 字节），有效期由 `JWT_EXPIRATION_SECONDS` 配置。
- 前端开发代理将 `/api` 转发到 Spring Boot。若后端未启动，页面仍使用内置演示数据。

## 登录接口约定

前端使用 JWT Bearer 认证，调用 `POST /api/auth/login`、`GET /api/auth/me` 和 `POST /api/auth/logout`。登录接口返回统一结构 `{ code, msg, data: { token, tokenType, expiresIn, user } }`，用户数据为 `{ id, username, displayName, roles }`。Pinia 认证 Store 持有用户状态，并将用户资料和 Token 保存到 `sessionStorage`；刷新页面后会调用 `/api/auth/me` 重新校验 Token。后续 API 自动发送 `Authorization: Bearer <token>`。后端使用 Spring Security 校验密码及保护接口；JWT 为无状态令牌，退出时前端清除令牌，令牌会在有效期结束后失效。

## 目录

`frontend/src` 包含大屏页面、图表组件与 API；后端启动类为 `ProjectApplication`，按 `common`、`config`、`controller`、`service`、`service.impl`、`mapper`、`model.entity`、`model.dto` 分层，JWT 用户加载逻辑位于 `security`。自定义 MyBatis SQL XML 放在 `backend/src/main/resources/mapper`。

## 后端注释规范

新增或修改 Java 代码时，为类、接口、公开方法及关键字段补充中文 JavaDoc；对认证、数据转换和资源清理等非直观流程添加简洁行内注释。注释应说明职责、参数或重要行为，不重复描述代码表面语义。
