<template>
  <canvas ref="canvas" class="scene"></canvas>
</template>
<script setup>
import {ref, onMounted, onBeforeUnmount} from 'vue'
import * as THREE from 'three'

const canvas = ref();
let renderer, scene, camera, points, frame

// 按窗口比例更新渲染器和相机，避免画面拉伸。
function resize() {
  if (!renderer) return;
  renderer.setSize(innerWidth, innerHeight);
  camera.aspect = innerWidth / innerHeight;
  camera.updateProjectionMatrix()
}

// 每帧轻微旋转粒子层，形成动态背景效果。
function animate() {
  frame = requestAnimationFrame(animate);
  points.rotation.y += .00025;
  renderer.render(scene, camera)
}

onMounted(() => {
  // 初始化 Three.js 场景、透视相机和透明 WebGL 画布。
  scene = new THREE.Scene();
  camera = new THREE.PerspectiveCamera(55, innerWidth / innerHeight, .1, 100);
  camera.position.z = 28;
  renderer = new THREE.WebGLRenderer({canvas: canvas.value, alpha: true, antialias: true});
  renderer.setPixelRatio(Math.min(devicePixelRatio, 2));
  // 生成随机分布的粒子点并加入场景。
  const geo = new THREE.BufferGeometry(), arr = [];
  for (let i = 0; i < 700; i++) arr.push((Math.random() - .5) * 60, (Math.random() - .5) * 32, (Math.random() - .5) * 20);
  geo.setAttribute('position', new THREE.Float32BufferAttribute(arr, 3));
  points = new THREE.Points(geo, new THREE.PointsMaterial({
    color: 0x12c9e8,
    size: .055,
    transparent: true,
    opacity: .62
  }));
  scene.add(points);
  resize();
  addEventListener('resize', resize);
  animate()
})
onBeforeUnmount(() => {
  // 停止动画循环并释放渲染器，防止组件卸载后继续占用资源。
  cancelAnimationFrame(frame);
  removeEventListener('resize', resize);
  renderer?.dispose()
})
</script>
