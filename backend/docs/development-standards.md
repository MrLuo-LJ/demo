# 后端开发规范

## 1. 适用范围

适用于 `backend/` 的 Java、SQL、配置和测试变更。当前技术栈为 Java 17 编译目标、Spring Boot 3.4.1、Spring Security、MyBatis-Plus 3.5.19、MySQL 和 Maven。新增代码应遵循下述约定。现有代码可随相关需求逐步调整，避免无关的全量格式化。

## 2. 目录与分层

基础包为 `com.example.dashboard`。

| 目录 | 职责 |
| --- | --- |
| `controller` | 定义 HTTP 路径、校验参数、调用服务并返回响应 |
| `service`、`service.impl` | 业务规则、查询编排和事务边界 |
| `mapper` | MyBatis-Plus 数据访问接口 |
| `model.entity` | 数据库表映射 |
| `model.dto` | 接口请求与响应模型 |
| `security`、`config` | 用户加载、安全链和框架配置 |
| `common` | 统一响应和异常处理 |
| `src/main/resources/mapper` | 自定义 MyBatis XML |
| `db/mysql` | 表结构脚本 |
| `src/test/java` | 单元和集成测试 |

调用方向为 Controller → Service → Mapper。Controller 不直接执行 SQL。Service 不依赖 HTTP 请求对象。实体与接口 DTO 分开，避免将密码哈希等持久化字段返回客户端。通过构造器注入依赖。

## 3. Java 编码

- 类名使用 PascalCase，方法和字段使用 camelCase，常量使用 `UPPER_SNAKE_CASE`。沿用 `XxxController`、`XxxService`、`XxxServiceImpl`、`XxxMapper` 命名。
- 使用四空格缩进。每个顶级类型独立文件，显式导入所用类型。沿用中文 JavaDoc，说明公开接口、关键字段和非直观逻辑。
- 方法保持单一职责。业务状态值集中定义为枚举或常量，说明与数据库字典的对应关系。
- 金额和精确库存使用 `BigDecimal`，明确精度与舍入规则。时间类型按语义选择 `LocalDate`、`Instant` 或带时区类型，跨系统约定时区。
- 可用 Lombok 简化数据对象，避免为包含密码的对象生成会泄露字段的 `toString`。使用 Java 17 支持的语法。
- 使用 SLF4J 参数化日志。生产代码禁止打印密码、Token、密钥和完整敏感请求体。

## 4. REST 接口

- 保持 `/api` 前缀，按业务组织资源路径。查询使用 GET，创建使用 POST，更新根据语义选择 PUT 或 PATCH。
- 返回 `Result<T>`，成功响应包含 `code`、`msg`、`data`。HTTP 状态码应与失败类型一致，避免用 HTTP 200 包装错误。
- 请求 DTO 使用 Jakarta Validation，例如 `@NotBlank`、`@Positive`，并在入口启用校验。列表接口限制页大小并定义默认值。
- 新增接口优先使用明确的响应 DTO。与前端同步字段名、类型、空值含义和分页结构。修改已有契约前检查调用方。

示例沿用现有响应结构，业务服务返回专用 DTO。

```java
@GetMapping("/{id}")
public Result<MedicineDetailResponse> detail(@PathVariable @Positive Long id) {
    return Result.success(medicineService.getDetail(id));
}
```

此示例中的业务类型需按实际功能实现。路径参数校验需确认方法校验配置及异常映射。

## 5. 数据访问与事务

- 简单查询使用 MyBatis-Plus；复杂聚合和关联放在 XML 中，`namespace` 与 Mapper 全限定名一致。
- 使用 `#{}` 绑定参数。动态列名和排序字段通过服务端白名单映射，禁止将用户输入直接传给 `${}`。
- 对启用状态、软删除、空值和时间边界明确过滤规则。核对表结构与字典含义，尤其是采购状态、库存单位和批次有效期。
- 查询列表限制返回量。关联字段类型保持一致，性能变更用代表性数据和 `EXPLAIN` 验证。检查 N+1 查询及必要索引。
- 多步写操作在 Service 的公开方法上按需使用 `@Transactional`。检查异常回滚、自调用限制和并发更新。库存扣减等写操作须考虑原子条件更新或乐观锁。
- 数据库变更提供可审查的迁移脚本，评估数据兼容、备份和回滚方案。未经授权不对生产数据执行变更。

## 6. 认证与安全

- Spring Security 负责服务端认证授权。新增接口默认要求认证，公开路径须明确评审。涉及角色或敏感字段时实施服务端权限检查。
- JWT 使用配置注入的签名密钥，校验签名、有效期和 issuer。生产环境必须使用独立随机密钥，禁止使用仓库中的开发默认值。
- 密码使用 BCrypt 哈希。登录失败返回通用提示，评估限流及审计。禁止将密码或 Token 写入日志。
- 明确令牌过期、账号禁用、角色变更和注销的生效策略。当前无状态 JWT 在到期前可能继续有效，需按业务要求设计撤销或账号状态校验。
- CORS 按部署环境设置允许的来源。对供应商联系人等个人信息实施最小字段暴露。

## 7. 异常与日志

- 使用 `GlobalExceptionHandler` 将业务错误、参数错误和认证错误映射为约定的 HTTP 状态及 `Result`。未知错误返回通用 500 信息，内部详情仅记服务端日志。
- 不吞异常，不在每层重复记录同一异常。日志包含定位所需的操作和安全标识，避免输出 SQL 参数中的敏感信息。
- 安全过滤器产生的 401、403 需要单独检查响应格式，必要时配置认证入口和拒绝处理器。

## 8. 配置与构建

- 环境配置通过 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD`、`JWT_SECRET` 和 `CORS_ALLOWED_ORIGINS` 注入。提交配置前检查凭据及开发默认值的使用范围。
- 使用 JDK 17 或经验证兼容的较新 JDK。IDE、Maven Runner 和命令行保持一致。较新 JDK 需要显式配置 Lombok 注解处理，检查编译器配置。
- 在 `backend/` 下运行 `mvn test`。打包时运行 `mvn verify`，记录实际结果及环境限制。构建失败时先检查第一条编译错误和 `mvn -version`。

## 9. 测试

- 使用 JUnit 5 和 Mockito 测试业务规则、空结果及异常分支。测试名描述场景和预期结果。
- 使用 MockMvc 检查路径、校验、状态码、响应结构和权限。覆盖未登录、过期令牌、权限不足及正常访问。
- 自定义 SQL 使用隔离的 MySQL 测试库验证关联、空值和日期边界。测试不得依赖或修改真实业务数据。
- 测试应包含断言。生成密码哈希等本地工具不应作为唯一的自动化测试。

## 10. 提交前检查

- [ ] 分层清晰，接口 DTO 不暴露敏感字段。
- [ ] 参数校验、权限和异常响应已检查。
- [ ] SQL 参数安全，统计口径和索引已核对。
- [ ] 写操作的事务与并发行为已评估。
- [ ] 前端契约和必要文档已同步。
- [ ] 相关测试通过，未提交密钥、构建产物或本地配置。
