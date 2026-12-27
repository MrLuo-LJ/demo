<template>
  <section class="panel">
    <header><span class="panel-mark"></span>
      <h2>{{ title }}</h2>
      <slot name="extra"/>
    </header>
    <div ref="el" class="chart"></div>
  </section>
</template>
<script setup lang="ts">
import {ref, shallowRef, onMounted, onBeforeUnmount, watch, nextTick} from 'vue'
import * as echarts from 'echarts'
import type {ECharts, EChartsOption} from 'echarts'

const props = defineProps<{title: string; option: EChartsOption}>()
const el = ref<HTMLDivElement | null>(null)
// shallowRef 避免 Vue 深度代理 ECharts 内部实例对象。
const chart = shallowRef<ECharts | null>(null)
const resize = (): void => chart.value?.resize()
onMounted(async () => {
  await nextTick()
  if (!el.value) return
  // DOM 挂载后初始化图表实例，并同步容器尺寸变化。
  chart.value = echarts.init(el.value)
  chart.value.setOption(props.option)
  window.addEventListener('resize', resize)
})
watch(() => props.option, (option) => chart.value?.setOption(option, true), {deep: true})
onBeforeUnmount(() => {
  // 移除全局监听并释放 ECharts 资源，避免页面切换后残留实例。
  window.removeEventListener('resize', resize)
  chart.value?.dispose()
  chart.value = null
})
</script>
