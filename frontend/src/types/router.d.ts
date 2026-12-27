import 'vue-router'

declare module 'vue-router' {
  /** 扩展路由元信息，用于标记登录保护和仅游客可访问页面。 */
  interface RouteMeta {
    requiresAuth?: boolean
    publicOnly?: boolean
  }
}

export {}
