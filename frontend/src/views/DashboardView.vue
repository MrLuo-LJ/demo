<template>
  <main class="erp-shell">
    <header class="topbar">
      <RouterLink class="brand" :to="{ name: 'overview' }">
        <span class="brand-mark">✚</span><span>MED<span class="cyan">·</span>ERP</span>
        <small>智慧药品供应链平台</small>
      </RouterLink>
      <nav class="main-nav">
        <RouterLink
          v-for="item in pages"
          :key="item.name"
          :to="{ name: item.name }"
          :class="{ active: route.name === item.name }"
          >{{ item.label }}</RouterLink
        >
      </nav>
      <div class="user-tools">
        <i class="pulse"></i>系统运行中 <span class="divider">|</span>{{ clock
        }}<button class="user" @click="handleLogout">
          {{ currentUser?.displayName || "管理员" }} ↗
        </button>
      </div>
    </header>
    <RouterView />
    <footer>
      <span>MED·ERP　SMART PHARMACY OPERATIONS</span
      ><span>© 2026 MEDICINE ERP <i class="pulse"></i> LIVE</span>
    </footer>
  </main>
</template>
<script setup lang="ts">
import { computed, onBeforeUnmount, ref } from "vue";
import { RouterLink, RouterView, useRoute, useRouter } from "vue-router";
import { storeToRefs } from "pinia";
import { logout as logoutRequest } from "../api/auth";
import { useAuthStore } from "../stores/auth";
const pages = [
  { name: "overview", label: "运营总览" },
  { name: "supply-map", label: "供应链地图" },
  { name: "medicine-graph", label: "药品知识图谱" },
  { name: "warehouse-3d", label: "仓储三维" },
];
const route = useRoute(),
  router = useRouter(),
  auth = useAuthStore(),
  { currentUser } = storeToRefs(auth),
  now = ref(new Date());
const clock = computed(() =>
    now.value.toLocaleTimeString("zh-CN", { hour12: false }),
  ),
  timer = window.setInterval(() => (now.value = new Date()), 1000);
async function handleLogout() {
  try {
    await logoutRequest();
  } catch {
  } finally {
    auth.clearAuth();
    await router.replace({ name: "login" });
  }
}
onBeforeUnmount(() => window.clearInterval(timer));
</script>
