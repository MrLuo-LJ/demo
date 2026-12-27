<template>
  <div class="route-page">
    <section class="titlebar">
      <div>
        <span class="eyebrow">GEOGRAPHIC INTELLIGENCE</span>
        <h1>供应链地理分布</h1>
        <p>SUPPLIER & MANUFACTURER NETWORK</p>
      </div>
      <div class="filters">
        <button
          v-for="f in filters"
          :key="f"
          class="chip"
          :class="{ active: filter === f }"
          @click="filter = f"
        >
          {{ f }}
        </button>
      </div>
    </section>
    <section class="panel full-map">
      <header>
        <div>
          <small>NETWORK MAP</small>
          <h2>
            全国供应商与生产厂家 <em>· {{ filter }}</em>
          </h2>
        </div>
        <span class="muted">地址档案 · 示意坐标</span>
      </header>
      <div class="map-canvas large-map">
        <MapBackdrop /><button
          v-for="(p, i) in pins"
          :key="p.name"
          class="map-pin"
          :style="{ left: p.x + '%', top: p.y + '%' }"
          @click="selected = p.name"
        >
          <i :class="i % 2 ? 'producer-pin' : ''" /><span
            >{{ p.name }}<b>{{ p.count }}</b></span
          >
        </button>
        <div class="map-legend">
          <i />供应商 <i class="legend2" />生产厂家　·　连线为业务关系示意
        </div>
        <div v-if="selected" class="map-pop">
          {{ selected }}<button @click="selected = ''">×</button
          ><small>关联供应商 / 厂家档案</small>
        </div>
      </div>
    </section>
  </div>
</template>
<script setup lang="ts">
import { ref } from "vue";
import MapBackdrop from "../components/MapBackdrop.vue";
const filters = ["全部", "供应商", "生产厂家"];
const filter = ref("全部"),
  selected = ref("");
const pins = [
  { name: "北京", x: 65, y: 26, count: "12" },
  { name: "上海", x: 76, y: 56, count: "08" },
  { name: "广州", x: 65, y: 76, count: "06" },
  { name: "成都", x: 46, y: 57, count: "04" },
  { name: "武汉", x: 61, y: 53, count: "07" },
  { name: "西安", x: 52, y: 42, count: "03" },
  { name: "沈阳", x: 72, y: 22, count: "05" },
];
</script>
