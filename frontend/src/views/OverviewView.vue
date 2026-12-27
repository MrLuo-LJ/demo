<template>
  <div class="route-page">
    <section class="titlebar">
      <div>
        <span class="eyebrow">MEDICINE SUPPLY CHAIN · COMMAND CENTER</span>
        <h1>药品供应链运营中心</h1>
        <p>PHARMACEUTICAL SUPPLY CHAIN · OPERATIONS OVERVIEW</p>
      </div>
      <span class="sync"><i class="pulse"></i>数据已同步</span>
    </section>
    <div class="metric-row">
      <article
        v-for="m in metrics"
        :key="m.label"
        class="metric-card"
        @click="show(m.label)"
      >
        <span
          >{{ m.label }} <b>{{ m.icon }}</b></span
        ><strong>{{ m.value }}</strong
        ><small>{{ m.note }}</small>
        <div class="spark">
          <i v-for="(n, i) in m.bars" :key="i" :style="{ height: n + '%' }" />
        </div>
      </article>
    </div>
    <div class="overview-grid">
      <section class="panel map-panel">
        <header>
          <div>
            <small>SUPPLY NETWORK</small>
            <h2>供应链分布 <em>· 全国视图</em></h2>
          </div>
          <RouterLink class="text-btn" :to="{ name: 'supply-map' }"
            >打开地图 ↗</RouterLink
          >
        </header>
        <div class="map-canvas">
          <MapBackdrop /><button
            v-for="p in pins"
            :key="p.name"
            class="map-pin"
            :style="{ left: p.x + '%', top: p.y + '%' }"
            @click="show(p.name)"
          >
            <i /><span
              >{{ p.name }}<b>{{ p.count }}</b></span
            >
          </button>
        </div>
      </section>
      <section class="panel">
        <header>
          <div>
            <small>INVENTORY ALERT</small>
            <h2>库存预警 <em>· 3 项待关注</em></h2>
          </div>
          <button class="text-btn" @click="show('库存预警')">查看全部 ↗</button>
        </header>
        <div class="alert-list">
          <button
            v-for="a in alerts"
            :key="a.name"
            class="alert-item"
            @click="show(a.name)"
          >
            <span class="alert-icon">!</span
            ><span class="alert-name"
              ><b>{{ a.name }}</b
              ><small>{{ a.code }} · {{ a.type }}</small></span
            ><span class="stock"
              ><b>{{ a.stock }}</b
              ><small>当前库存</small></span
            ><span class="risk">{{ a.risk }}</span>
          </button>
        </div>
      </section>
      <section class="panel">
        <header>
          <div>
            <small>PROCUREMENT FLOW</small>
            <h2>采购动态 <em>· 最近更新</em></h2>
          </div>
          <button class="text-btn" @click="show('采购管理')">采购管理 ↗</button>
        </header>
        <div class="purchase-list">
          <button v-for="p in purchases" :key="p.id" @click="show(p.id)">
            <span class="order-dot" /><span class="order-info"
              ><b>{{ p.vendor }}</b
              ><small>{{ p.id }} · {{ p.date }}</small></span
            ><strong>{{ p.amount }}</strong
            ><span class="status" :class="p.cls">{{ p.status }}</span>
          </button>
        </div>
      </section>
      <section class="panel chart-panel">
        <header>
          <div>
            <small>INBOUND ANALYTICS</small>
            <h2>入库趋势 <em>· 近 7 日</em></h2>
          </div>
          <button class="text-btn" @click="show('入库记录')">入库明细 ↗</button>
        </header>
        <div class="chart-legend">
          <i />入库批次 <i class="legend3" />采购金额
        </div>
        <div class="bars">
          <div v-for="(n, i) in chart" :key="i" class="bar-group">
            <div class="bar" :style="{ height: n + '%' }">
              <i :style="{ height: n * 0.7 + '%' }" />
            </div>
            <small>{{ days[i] }}</small>
          </div>
        </div>
      </section>
    </div>
    <el-dialog v-model="dialog" :title="selected" width="440px"
      ><p>此入口可连接对应的业务列表或详情页面。</p></el-dialog
    >
  </div>
</template>
<script setup lang="ts">
import { onMounted, ref } from "vue";
import { RouterLink } from "vue-router";
import MapBackdrop from "../components/MapBackdrop.vue";
import { getDashboard } from "../api/dashboard.ts";
const dialog = ref(false),
  selected = ref("");
function show(s: string) {
  selected.value = s;
  dialog.value = true;
}
const metrics = [
  {
    label: "药品品种",
    value: "1,286",
    note: "在档药品 · 查看档案",
    icon: "✚",
    bars: [30, 45, 38, 60, 48, 72, 54, 82],
  },
  {
    label: "库存预警",
    value: "23",
    note: "低于库存预警值",
    icon: "⌁",
    bars: [60, 42, 70, 48, 75, 46, 82, 62],
  },
  {
    label: "待审核采购",
    value: "08",
    note: "等待审核处理",
    icon: "⇄",
    bars: [38, 58, 42, 64, 50, 70, 55, 80],
  },
  {
    label: "本月入库金额",
    value: "¥ 286.4万",
    note: "采购批发金额 · 本月",
    icon: "↗",
    bars: [30, 42, 52, 45, 66, 55, 74, 88],
  },
];
const alerts = [
  {
    name: "阿莫西林胶囊",
    code: "M-10028",
    type: "抗感染药",
    stock: 128,
    risk: "低库存",
  },
  {
    name: "布洛芬缓释胶囊",
    code: "M-10041",
    type: "解热镇痛药",
    stock: 86,
    risk: "低库存",
  },
  {
    name: "氯化钠注射液",
    code: "M-10056",
    type: "注射剂",
    stock: 204,
    risk: "临期",
  },
];
const purchases = [
  {
    id: "CG20261217008",
    vendor: "华东医药供应链有限公司",
    date: "今天 10:24",
    amount: "¥ 28,640",
    status: "待审核",
    cls: "pending",
  },
  {
    id: "CG20261217006",
    vendor: "国药控股区域配送中心",
    date: "今天 09:18",
    amount: "¥ 16,280",
    status: "审核通过",
    cls: "done",
  },
  {
    id: "CG20261216031",
    vendor: "康源医药有限公司",
    date: "昨天 16:42",
    amount: "¥ 42,160",
    status: "待入库",
    cls: "storage",
  },
];
const pins = [
    { name: "北京", x: 65, y: 26, count: "12" },
    { name: "上海", x: 76, y: 56, count: "08" },
    { name: "广州", x: 65, y: 76, count: "06" },
    { name: "成都", x: 46, y: 57, count: "04" },
    { name: "武汉", x: 61, y: 53, count: "07" },
  ],
  chart = [42, 58, 48, 79, 60, 91, 68],
  days = ["周一", "周二", "周三", "周四", "周五", "周六", "周日"];
  onMounted(async () => {
    const data = await getDashboard();
    console.log("Dashboard data:", data);
  });
</script>
