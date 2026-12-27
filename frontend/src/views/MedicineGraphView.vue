<template>
  <div class="route-page">
    <section class="titlebar">
      <div>
        <span class="eyebrow">MEDICINE RELATIONSHIP NETWORK</span>
        <h1>药品供应链关系图谱</h1>
        <p>MEDICINE · PURCHASE · BATCH · SUPPLIER</p>
      </div>
      <button class="outline" @click="filterOpen = !filterOpen">
        关系筛选⌄
      </button>
    </section>
    <div class="graph-layout graph-page-layout">
      <section class="panel graph-panel">
        <header>
          <div>
            <small>RELATIONSHIP GRAPH</small>
            <h2>药品关联网络 <em>· 点击节点查看详情</em></h2>
          </div>
          <span class="muted">药品 / 厂家 / 供应商 / 采购 / 批次</span>
        </header>
        <div class="graph-stage">
          <svg viewBox="0 0 900 540" class="graph-lines">
            <path v-for="edge in edges" :key="edge" :d="edge" /></svg
          ><button
            v-for="node in nodes"
            :key="node.name"
            class="graph-node"
            :class="node.kind"
            :style="{ left: node.x + '%', top: node.y + '%' }"
            @click="selected = node"
          >
            <i>{{ node.icon }}</i
            ><span
              >{{ node.name }}<small>{{ node.kindLabel }}</small></span
            >
          </button>
          <div class="graph-caption">
            现有数据库关系可视化；不包含药理、适应症或相互作用知识
          </div>
        </div>
      </section>
      <aside class="panel graph-aside">
        <header>
          <div>
            <small>NODE INSIGHT</small>
            <h2>节点详情</h2>
          </div>
        </header>
        <template v-if="selected"
          ><div class="graph-stat">
            <b>{{ selected.kindLabel }}</b
            ><strong>{{ selected.name }}</strong
            ><small>当前选中节点</small>
          </div>
          <p class="muted">点击其他节点查看关联记录。</p></template
        ><template v-else
          ><div
            v-for="k in ['药品', '生产厂家', '供应商', '采购单 / 批次']"
            :key="k"
            class="graph-stat"
          >
            <b>{{ k }}</b
            ><strong>—</strong><small>来自现有业务档案</small>
          </div>
          <p class="muted">
            图谱按药品、采购单、厂家、供应商与入库批次关联生成。
          </p></template
        >
      </aside>
    </div>
  </div>
</template>
<script setup lang="ts">
import { ref } from "vue";
const filterOpen = ref(false);
const selected = ref<any>(null);
const nodes = [
  {
    name: "阿莫西林胶囊",
    kind: "medicine",
    kindLabel: "药品",
    icon: "✚",
    x: 48,
    y: 46,
  },
  {
    name: "华东制药厂",
    kind: "producer",
    kindLabel: "生产厂家",
    icon: "⌂",
    x: 20,
    y: 23,
  },
  {
    name: "康源医药",
    kind: "provider",
    kindLabel: "供应商",
    icon: "◇",
    x: 77,
    y: 23,
  },
  {
    name: "采购单 CG008",
    kind: "order",
    kindLabel: "采购单",
    icon: "⇄",
    x: 77,
    y: 73,
  },
  {
    name: "批次 B202612",
    kind: "batch",
    kindLabel: "入库批次",
    icon: "▦",
    x: 20,
    y: 73,
  },
];
const edges = [
  "M450 250 Q330 160 180 125",
  "M450 250 Q570 160 710 125",
  "M450 250 Q580 350 710 395",
  "M450 250 Q320 350 180 395",
];
</script>
