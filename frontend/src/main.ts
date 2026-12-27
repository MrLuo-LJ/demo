import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import './styles/index.css'
import App from './App.vue'
import router from './router'
import { pinia } from './stores/pinia'

// 注册路由与 Element Plus 后挂载整个 Vue 应用。
createApp(App).use(pinia).use(router).use(ElementPlus).mount('#app')
