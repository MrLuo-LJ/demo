# 数据运营可视化大屏项目开发 Skill

## 适用范围

本 Skill 用于在当前仓库中继续开发、维护和排查问题。项目是 Vue 3 + TypeScript 前端与 Spring Boot 后端组成的数据可视化大屏，使用 ECharts、Three.js、Element Plus、MyBatis-Plus、MySQL、Spring Security 和 JWT。

## 项目目标与当前状态

- 前端负责登录、路由权限、大屏展示、图表渲染和 API 调用。
- 后端负责认证授权、业务逻辑、数据查询和统一响应。
- 数据来自已有 MySQL 数据库；不要假设数据库为空，也不要擅自初始化或覆盖业务数据。
- 后端启动类为 `backend/src/main/java/com/example/dashboard/ProjectApplication.java`。
- 后端 API 端口当前配置为 `8081`；启动完成时 `StartupInfoLogger` 会输出接口就绪提示。
- 前端 Vite 开发端口默认为 `5173`，通过开发代理将 `/api` 请求转发给后端。

## 技术栈

### 前端

- Vue 3 Composition API、TypeScript、Vite、Vue Router
- Pinia 管理认证状态
- Axios 请求后端
- ECharts 图表、Three.js 场景效果、Element Plus UI
- Vue SFC 必须由 `@vitejs/plugin-vue` 处理；改 Vite 配置时保留 Vue 插件。

### 后端

- Spring Boot 3.4.1，Maven，Java 编译目标 17
- MyBatis-Plus 3.5.19、MySQL Connector/J
- Spring Security、Nimbus JWT、BCrypt
- Lombok；实体遵循传统 JavaBean 属性规范

运行后端时使用与 Java 17 及项目依赖兼容的 JDK。IDE Project SDK、Maven Runner JRE、模块语言级别和 Maven Compiler 目标应保持一致；不要把编译目标设置为 17、运行 SDK 却设成不兼容的旧版本。

## 标准目录约定

### 前端 `frontend/src`

- `api/`：按业务拆分的 API 函数，例如认证和大屏接口。
- `components/`：可复用 Vue 组件。
- `config/`：图表等静态配置。
- `router/`：路由定义和导航守卫。
- `stores/`：Pinia 状态，包括认证 Store。
- `styles/`：全局样式。
- `types/`：TypeScript API 和业务类型。
- `utils/`：Axios、Token 等通用工具。
- `views/`：路由页面，例如登录页和大屏页。

### 后端 `backend/src/main/java/com/example/dashboard`

- `ProjectApplication.java`：启动类和 Mapper 扫描入口。
- `common/`：`Result` 统一响应和全局异常处理。
- `config/`：Security、MVC、MyBatis-Plus 和启动提示等配置。
- `controller/`：HTTP 表现层，只处理请求、参数校验和响应。
- `service/`：业务接口；`service/impl/` 放实现。
- `mapper/`：继承 MyBatis-Plus Mapper 接口并负责数据访问。
- `model/entity/`：与数据库表对应的实体。
- `model/dto/`：请求和响应 DTO。
- `security/`：Spring Security 用户加载等认证组件。
- backend/src/main/resources/mapper/`：MyBatis XML 放在 `

手写 MyBatis XML 放在 `backend/src/main/resources/mapper/`。数据库表 SQL 脚本放在 `backend/db/medicine.sql/`。

## 关键数据流

### API 请求

1. Vue 页面通过 `api/` 函数发起 Axios 请求。
2. `utils/request.ts` 使用 `/api` 作为 base URL，并从 Token 工具读取令牌，存在时设置 `Authorization: Bearer <token>`。
3. Vite 开发代理将请求转到 Spring Boot。
4. Spring Security 对登录放行，对受保护接口验证 JWT。
5. Controller 调用 Service，Service 调用 Mapper，Mapper 访问 MySQL。
6. Controller 返回 `Result<T>`，Axios API 函数提取 `data` 给页面使用。

### 登录与会话恢复

- `POST /api/auth/login` 使用用户名、密码认证，密码校验通过 BCrypt 完成，后端返回 JWT 和用户资料。
- Pinia Store 持有 token、用户资料和会话校验状态；token 与用户资料保存在 `sessionStorage`，关闭当前标签页后会话数据清除。
- 页面刷新或访问受保护页面时，路由守卫调用 `/api/auth/me` 重新校验 Token。
- 登出时前端清除本地 Token 和用户信息。当前 JWT 为无状态令牌，后端登出接口不会使已签发 Token 即刻失效。

## API 和认证约定

- 统一返回 JSON 结构：`{ "code": 200, "msg": "success", "data": ... }`。
- 新增响应字段时同步更新后端 DTO 和前端 `types/` 类型。
- 当前接口包括：
  - `GET /api/health`：健康检查。
  - `GET /api/dashboard`：读取大屏数据，受认证保护。
  - `POST /api/auth/login`：登录。
  - `GET /api/auth/me`：获取当前登录用户，需 JWT。
  - `POST /api/auth/logout`：登出接口。
- Spring Security 过滤器链负责 JWT 验证；不要再在 MVC 拦截器里重复实现 Token 验证。
- 跨域由 `WebMvcConfig` 配置；开发默认允许 `http://localhost:5173`，可用 `CORS_ALLOWED_ORIGINS` 覆盖。
- JWT 由后端签发和验证。部署时通过 `JWT_SECRET` 设置至少 32 字节的随机密钥，不要提交生产密钥。

## 数据库和 MyBatis-Plus 约定

- 数据库连接使用 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD` 环境变量；开发默认值仅用于本机环境。
- 表字段使用下划线命名，MyBatis-Plus 开启下划线到驼峰映射。
- Entity 使用 `@TableName`、`@TableId` 等明确映射；Java 属性遵循 JavaBean getter/setter 规则，避免非标准字段命名。
- `User` 对应 `sys_user`，密码列保存 BCrypt 哈希，不保存明文密码。
- 公共 CRUD 使用 MyBatis-Plus Service/Mapper。复杂 SQL 才添加 XML，并保持 XML namespace 与 Mapper 全限定名一致。
- 分页插件由 `MybatisPlusConfig` 注册；新增分页查询时使用 MyBatis-Plus 分页模型。
- `createdAt` 和 `updatedAt` 的自动填充通过 `MetaObjectHandler` 维护。
- 修改现有数据库结构前先核对 `backend/db/mysql/sys_user.sql`、Entity 和实际表结构；不要对已有数据库执行破坏性操作。

## 后端分层职责

- Controller：接收 HTTP 参数、做输入校验、委托 Service、返回统一响应；不直接写 SQL 或塞入复杂业务逻辑。
- Service：承载业务规则、事务边界和跨 Mapper 协调；接口放 `service`，实现放 `service/impl`。
- Mapper：只负责数据库访问，继承对应 MyBatis-Plus Mapper 接口。
- Entity：持久化模型；DTO：接口输入输出模型。不要把 Entity 当作所有接口的传输对象。
- 全局错误通过 `GlobalExceptionHandler` 统一转换，避免 Controller 重复 try/catch。

## 注释与代码风格

- 新增或修改 Java 类时，给类、接口、公开方法和关键字段添加中文 JavaDoc。
- 对认证、数据转换、数据库自动填充等非直观逻辑添加简洁行内说明；避免逐行复述代码。
- 保持传统 JavaBean 规范，实体使用明确字段和 Lombok（项目现有风格为 `@Data`、`@NoArgsConstructor`、必要时 `@AllArgsConstructor`）。
- Vue 页面使用 `<script setup lang="ts">` 和明确的类型定义；不要在 API 边界使用无类型的 `any`。
- 组件负责展示和交互，API 调用放在 `api/`，跨页面认证状态放在 Pinia Store。
- 保持现有中文界面和深色大屏风格；避免无关的大规模重排或重命名。

## 常用命令

在 `frontend/` 目录运行：

```bash
npm install
npm run dev
npm run build
```

在 `backend/` 目录运行：

```bash
mvn clean
mvn spring-boot:run
```

后端启动提示会显示服务基地址、健康检查和大屏接口地址。当前 `application.yml` 端口为 `8081`；若端口配置改变，以实际启动日志为准。

## 维护说明

- 修改 API 契约时，同步修改 Controller/DTO、前端 API 函数和 TypeScript 类型。
- 修改受保护接口或角色约定时，同时检查 `SecurityConfig`、JWT claims、`DatabaseUserDetailsService` 和前端路由守卫。
- 修改图表数据时，检查 DTO、`DashboardService`、Mapper 查询、`dashboardCharts.ts` 和图表组件的数据映射。
- 遇到旧包名或旧 class 导致的编译/启动错误，先执行 Maven `clean` 并重新加载 Maven 项目，再根据第一条 `Caused by` 排查；不要通过忽略 class format 来掩盖构建产物不一致。
- 代码变更后按任务范围执行构建验证；不要把未运行的构建或测试描述为已通过。
