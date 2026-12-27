<template>
  <div class="container">

  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'

// 1. 定义 Props 类型与默认值
interface Props {
  title?: string
}
const props = withDefaults(defineProps<Props>(), {
  title: ''
})

// 2. 定义 Emits 事件
const emit = defineEmits<{
  (e: 'change', value: string): void
}>()


</script>

<style scoped lang="scss">
.container {}
</style>