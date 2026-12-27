import { createRouter, createWebHistory } from 'vue-router'
import DashboardView from '../views/DashboardView.vue'
import LoginView from '../views/LoginView.vue'
import OverviewView from '../views/OverviewView.vue'
import SupplyMapView from '../views/SupplyMapView.vue'
import MedicineGraphView from '../views/MedicineGraphView.vue'
import Warehouse3DView from '../views/Warehouse3DView.vue'
import { useAuthStore } from '../stores/auth'
import { pinia } from '../stores/pinia'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/login', name: 'login', component: LoginView, meta: { publicOnly: true } },
    {
      path: '/', component: DashboardView, redirect: { name: 'overview' }, meta: { requiresAuth: true },
      children: [
        { path: 'overview', name: 'overview', component: OverviewView },
        { path: 'supply-map', name: 'supply-map', component: SupplyMapView },
        { path: 'medicine-graph', name: 'medicine-graph', component: MedicineGraphView },
        { path: 'warehouse-3d', name: 'warehouse-3d', component: Warehouse3DView },
      ],
    },
  ],
})

/** 首次导航时恢复服务端 Session，并拦截未登录的大屏访问。 */
router.beforeEach(async (to) => {
  const authStore = useAuthStore(pinia)
  const user = await authStore.ensureSession()
  if (to.meta.requiresAuth && !user) {
    // 保存原目标地址，登录成功后返回用户原本访问的页面。
    return { name: 'login', query: { redirect: to.fullPath } }
  }
  if (to.meta.publicOnly && authStore.currentUser) return { name: 'overview' }
  return true
})

export default router
