<template>
  <div class="route-page">
    <section class="titlebar">
      <div>
        <span class="eyebrow">WAREHOUSE DIGITAL TWIN</span>
        <h1>仓储三维总览</h1>
        <p>WAREHOUSE INVENTORY · THREE-DIMENSIONAL VIEW</p>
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
    <div class="three-layout three-page-layout">
      <section class="panel three-panel">
        <header>
          <div>
            <small>INTERACTIVE WAREHOUSE SCENE</small>
            <h2>仓储数字孪生 <em>· 拖拽旋转 / 滚轮缩放</em></h2>
          </div>
          <span class="muted">库区示意</span>
        </header>
        <div ref="host" class="three-host">
          <div class="three-hint">
            DRAG TO ROTATE <span>SCROLL TO ZOOM</span>
          </div>
          <div class="warehouse-overlay">
            <span><i class="cube blue" />正常库存</span
            ><span><i class="cube amber" />低库存预警</span
            ><span><i class="cube red" />临期批次</span>
          </div>
          <button
            class="rack-label rack-a"
            @click="selected = 'A区 · 常用药品'"
          >
            A-01<br /><small>常用药品区</small></button
          ><button
            class="rack-label rack-b"
            @click="selected = 'B区 · 处方药品'"
          >
            B-02<br /><small>处方药品区</small></button
          ><button
            class="rack-label rack-c"
            @click="selected = 'C区 · 待检批次'"
          >
            C-03<br /><small>待检批次区</small>
          </button>
          <div v-if="selected" class="rack-pop">
            {{ selected }}<button @click="selected = ''">×</button>
          </div>
        </div>
      </section>
      <aside class="panel three-aside">
        <header>
          <div>
            <small>WAREHOUSE STATUS</small>
            <h2>仓储指标</h2>
          </div>
        </header>
        <div v-for="k in kpis" :key="k.name" class="warehouse-kpi">
          <span>{{ k.name }}</span
          ><b :class="k.cls"
            >{{ k.value }} <small>{{ k.unit }}</small></b
          >
        </div>
        <p class="muted">
          当前数据库暂无仓库、货架和库位表。该三维场景为交互式示意，接入真实库位后可呈现实际库存。
        </p>
      </aside>
    </div>
  </div>
</template>
<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from "vue";
import * as THREE from "three";
import { OrbitControls } from "three/addons/controls/OrbitControls.js";
const host = ref<HTMLElement | null>(null),
  filters = ["总览", "低库存", "临期批次"],
  filter = ref("总览"),
  selected = ref(""),
  kpis = [
    { name: "库存药品", value: "—", unit: "种", cls: "" },
    { name: "低库存品种", value: "—", unit: "种", cls: "amber-text" },
    { name: "临期批次", value: "—", unit: "批", cls: "red-text" },
  ];
let renderer: THREE.WebGLRenderer | undefined,
  scene: THREE.Scene,
  camera: THREE.PerspectiveCamera,
  frame = 0,
  resizeFn = () => {},
  controls: OrbitControls | undefined;
function rack(x: number, z: number, color: number) {
  const g = new THREE.Group();
  for (let y = 0; y < 3; y++) {
    const shelf = new THREE.Mesh(
      new THREE.BoxGeometry(2.1, 0.12, 0.55),
      new THREE.MeshStandardMaterial({
        color: 0x1c5367,
        metalness: 0.55,
        roughness: 0.42,
      }),
    );
    shelf.position.set(0, y * 0.72, 0);
    g.add(shelf);
    for (let n = 0; n < 3; n++) {
      const box = new THREE.Mesh(
        new THREE.BoxGeometry(0.42, 0.42, 0.42),
        new THREE.MeshStandardMaterial({
          color: n === 2 ? color : 0x27b7cf,
          emissive: n === 2 ? color : 0x07333c,
          emissiveIntensity: 0.4,
        }),
      );
      box.position.set(-0.65 + n * 0.65, y * 0.72 + 0.27, 0);
      g.add(box);
    }
  }
  g.position.set(x, 0, z);
  scene.add(g);
}
function init() {
  if (!host.value || renderer) return;
  scene = new THREE.Scene();
  scene.background = new THREE.Color(0x081520);
  scene.fog = new THREE.Fog(0x081520, 14, 32);
  camera = new THREE.PerspectiveCamera(
    42,
    host.value.clientWidth / host.value.clientHeight,
    0.1,
    100,
  );
  camera.position.set(8, 7, 11);
  camera.lookAt(0, 1, 0);
  renderer = new THREE.WebGLRenderer({ antialias: true });
  renderer.setPixelRatio(Math.min(devicePixelRatio, 2));
  renderer.setSize(host.value.clientWidth, host.value.clientHeight);
  host.value.prepend(renderer.domElement);
  controls = new OrbitControls(camera, renderer.domElement);
  controls.target.set(0, 1, 0);
  controls.enableDamping = true;
  scene.add(new THREE.AmbientLight(0x8ab8c8, 1.5));
  const light = new THREE.DirectionalLight(0x5deaff, 3);
  light.position.set(4, 10, 6);
  scene.add(light);
  const floor = new THREE.Mesh(
    new THREE.PlaneGeometry(22, 18),
    new THREE.MeshStandardMaterial({ color: 0x0b202c }),
  );
  floor.rotation.x = -Math.PI / 2;
  floor.position.y = -0.08;
  scene.add(floor);
  const grid = new THREE.GridHelper(20, 20, 0x1c8195, 0x164252);
  grid.position.y = -0.04;
  scene.add(grid);
  rack(-3, -1, 0xf6a54a);
  rack(0, -1, 0x31d5eb);
  rack(3, -1, 0xff5b68);
  rack(-3, 2, 0x31d5eb);
  rack(0, 2, 0xf6a54a);
  rack(3, 2, 0x31d5eb);
  resizeFn = () => {
    if (!host.value || !renderer) return;
    camera.aspect = host.value.clientWidth / host.value.clientHeight;
    camera.updateProjectionMatrix();
    renderer.setSize(host.value.clientWidth, host.value.clientHeight);
  };
  window.addEventListener("resize", resizeFn);
  const animate = () => {
    frame = requestAnimationFrame(animate);
    controls?.update();
    renderer?.render(scene, camera);
  };
  animate();
}
onMounted(init);
onBeforeUnmount(() => {
  cancelAnimationFrame(frame);
  window.removeEventListener("resize", resizeFn);
  controls?.dispose();
  renderer?.dispose();
});
</script>
