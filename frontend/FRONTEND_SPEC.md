# 药品供应链平台前端开发规范

## 1. 适用范围

适用于 `frontend/` 下的 Vue 3、TypeScript、Vite 项目，覆盖页面、组件、接口、状态管理、样式与构建。本文规定新增和改动代码的目标标准，已有代码按模块逐步迁移。

## 2. 目录与职责

```text
frontend/
├── src/
│   ├── api/          # 按业务域封装接口
│   ├── assets/       # 静态资源，按需创建
│   ├── components/   # 可复用 Vue 组件
│   ├── composables/  # 可复用组合式函数，按需创建
│   ├── config/       # 图表等配置
│   ├── constants/    # 跨模块常量，按需创建
│   ├── router/       # 路由和导航守卫
│   ├── stores/       # Pinia 状态
│   ├── styles/       # 全局样式和设计变量
│   ├── types/        # 共享类型与声明
│   ├── utils/        # 请求、会话等工具
│   ├── views/        # 路由页面
│   ├── App.vue
│   └── main.ts
├── index.html
├── package.json
├── tsconfig.json
└── vite.config.ts
```

沿用现有 `views/` 和 `stores/`。页面负责编排，接口统一放在 `api/`，跨页面状态放在 `stores/`。组件局部状态保留在组件内。按需创建目录，避免空目录。

## 3. 命名

- Vue 组件及页面采用多词大驼峰，例如 `ChartPanel.vue`、`LoginView.vue`。
- TS 工具和样式文件采用短横线，例如 `user-info.ts`、`theme-variables.css`。业务域文件可使用 `auth.ts` 等简洁名称。
- 变量与函数使用小驼峰，函数以动词开头，例如 `getDashboard`。布尔值使用 `is`、`has`、`should` 前缀。
- 固定常量使用大写下划线，例如 `TOKEN_STORAGE_KEY`。响应式状态和普通局部变量使用小驼峰。
- 类型采用大驼峰，接口使用 `I` 前缀或 `Type` 后缀，例如 `LoginPayloadType`。现有 `AuthUser` 等类型保留原名，重构时统一迁移。

## 4. HTML 与模板

- 使用 `main`、`header`、`section`、`aside`、`footer` 等语义标签，减少无意义包装。
- 类名采用短横线或 BEM。交互使用按钮和链接，确保键盘可操作，图标按钮提供可访问名称。
- 图片提供 `alt`，装饰图使用空 `alt`。首屏外图片使用 `loading="lazy"`。
- 静态样式放入 CSS。图谱坐标、进度条等运行时计算值允许通过 `:style` 绑定，固定外观使用类名。
- Vue 指令使用 `:`、`@`、`#` 缩写，列表使用稳定的 `key`。

## 5. CSS

- 使用短横线或 BEM 命名，预处理器嵌套最多三层。优先使用 `rem`、百分比和视口单位，边框等细节可使用像素。
- 将重复颜色、间距和层级定义为 CSS 变量，集中维护于 `styles/`。图表配置中的颜色从共享主题取值。
- 层级使用统一变量，例如 `--z-header`、`--z-overlay`，避免随意增加数值。
- 组件独有样式放在 `<style scoped>`，跨页面样式按职责拆分。优先避免 `!important`。

## 6. TypeScript 与 JavaScript

- 使用 `const`，需要重新赋值时使用 `let`，禁止 `var`。优先使用箭头函数处理回调。
- 禁止显式 `any`，不确定数据使用 `unknown` 并进行类型收窄。共享结构在 `types/` 定义并复用。
- 显式标注函数参数和返回值，回调参数可依赖上下文推断。异步函数返回 `Promise<T>`。
- 异步业务优先使用 `async/await`，处理异常并保证加载状态复位。复杂分支拆分为命名函数，避免深层嵌套。
- 有业务含义的阈值抽为常量。数组转换优先使用 `map`、`filter`、`reduce`。
- 接口在 `api/` 使用统一的 `utils/request.ts` 实例，响应使用 `ApiResponse<T>`。校验外部数据，避免直接信任类型断言。

## 7. Vue 与状态管理

- 使用 `<script setup lang="ts">` 和组合式 API。定义 props 类型，为可选属性提供适当默认值，对业务约束进行校验。声明事件类型。
- 派生数据使用无副作用的 `computed`。仅在需要执行副作用时使用 `watch`。
- 事件处理函数使用 `handle` 前缀。定时器、事件监听、图表和 WebGL 资源在卸载时清理。
- 路由页面使用动态 `import()`。认证状态集中在 Pinia，路由守卫处理登录跳转，服务端独立验证权限。

## 8. 格式与质量检查

- 使用两空格缩进、单引号、语句末尾分号，文件以换行结束。格式交由 Prettier 统一处理。
- 使用 ESLint 检查未使用变量、Vue 模板和 TypeScript 问题，生产代码禁止 `console`。
- 保持 `tsconfig.json` 中的 `strict`、`noUnusedLocals`、`noUnusedParameters`。提交前执行 `vue-tsc --noEmit` 和 `npm run build`。
- 当前尚未配置 ESLint、Prettier 和类型检查脚本。接入后统一提供 `lint`、`format`、`typecheck` 脚本，并在 CI 中运行检查和构建。

## 9. 性能与资源

- 页面按路由懒加载，体积较大的 ECharts、Three.js 模块按需加载。评估构建产物体积。
- 静态图片压缩，适合时使用 WebP。高频滚动、调整尺寸事件使用节流或防抖。
- 大列表按数据规模采用虚拟滚动，避免不必要的深度监听。图表实例卸载时销毁，三维场景释放几何体、材质和渲染器并取消动画帧。
- 尊重用户减少动态效果的系统偏好，控制持续动画的资源占用。

## 10. 安全

- 禁止在前端代码和仓库中保存密钥。禁止将敏感信息写入 `localStorage`。现有 JWT 使用 `sessionStorage`，仍可被脚本读取。评估与后端协作使用 `HttpOnly`、`Secure`、合适的 `SameSite` Cookie，并同步设计 CSRF 防护。
- 避免 `v-html` 渲染不可信内容，确需使用时进行可信的 HTML 净化。校验用户输入与跳转目标。
- 每个受保护接口由后端校验身份和权限。前端守卫用于导航体验。使用 HTTPS，认证失败时清理会话并引导登录。
- 使用 Cookie 认证时对状态变更请求实施 CSRF 防护，按后端约定传递和校验 CSRF Token。

## 11. Git 与交付

提交信息采用 `type(scope): content`，例如 `fix(auth): 修复登录跳转`。类型使用 `feat`、`fix`、`docs`、`style`、`refactor`、`perf`、`test`、`chore`。提交前检查变更，避免提交 `node_modules/`、`dist/`、本地环境文件及敏感信息。

## 12. 当前落地事项

1. 清理或修复 `src/api/test.ts` 和 `src/components/test.vue` 的类型及未使用声明错误。
2. 为 `MedicineGraphView.vue` 的节点定义类型，移除 `any`，为 `SceneBackdrop.vue` 启用 TypeScript。
3. 将路由页面改为动态导入，逐步提取样式颜色和层级变量。
4. 接入格式与静态检查工具，统一现有单双引号及分号风格。
5. 与后端核验接口权限、会话存储方案和 CSRF 防护，完成后补充集成测试。

上述事项依据本次前端检查整理。后端安全措施需要单独验证。
