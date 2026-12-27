<template>
  <main class="login-page">
    <SceneBackdrop />
    <div class="login-glow login-glow-left"></div>
    <div class="login-glow login-glow-right"></div>

    <section class="login-shell">
      <div class="login-brand">
        <div class="brand-icon"><span></span><span></span><span></span></div>
        <div>
          <strong>DATA<span>VISION</span></strong>
          <small>INTELLIGENCE PLATFORM</small>
        </div>
      </div>

      <div class="login-card">
        <div class="login-heading">
          <span class="eyebrow">SECURE ACCESS</span>
          <h1>欢迎回来</h1>
          <p>登录以进入数据运营中心</p>
        </div>

        <el-form ref="formRef" :model="form" :rules="rules" label-position="top" size="large"
          @keyup.enter="handleSubmit">
          <el-form-item label="账号" prop="username">
            <el-input v-model.trim="form.username" autocomplete="username" placeholder="请输入账号" clearable>
              <template #prefix><span class="input-prefix">ID</span></template>
            </el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="form.password" type="password" autocomplete="current-password" placeholder="请输入密码"
              show-password>
              <template #prefix><span class="input-prefix">••</span></template>
            </el-input>
          </el-form-item>
          <el-button class="login-submit" type="primary" :loading="loading" @click="handleSubmit">
            登 录
            <span v-if="!loading" class="submit-arrow">→</span>
          </el-button>
        </el-form>

        <div class="login-security"><i></i>安全加密连接 · SESSION AUTHENTICATION</div>
      </div>

      <footer class="login-footer">
        <span>数据运营中心</span>
        <span>DATA VISUALIZATION PLATFORM</span>
      </footer>
    </section>
  </main>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import axios from 'axios'
import SceneBackdrop from '../components/SceneBackdrop.vue'
import { login } from '../api/auth'
import { useAuthStore } from '../stores/auth'
import { getCurrentUser } from '../api/auth'

interface LoginForm {
  username: string
  password: string
}

// Element Plus 表单实例负责执行字段校验。
const formRef = ref<FormInstance>()
const form = reactive<LoginForm>({ username: '', password: '' })
const loading = ref(false)
const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const rules: FormRules<LoginForm> = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

/** 根据 HTTP 状态将接口错误转换成适合用户阅读的提示。 */
function getErrorMessage(error: unknown): string {
  if (axios.isAxiosError<{ msg?: string; message?: string }>(error)) {
    if (error.response?.status === 404) return '后端登录接口尚未接入'
    if (!error.response) return '无法连接登录服务，请检查后端是否启动'
    return error.response?.data?.msg || error.response?.data?.message || '账号或密码错误，请重试'
  }
  return '登录失败，请稍后重试'
}

/** 校验账号密码、提交登录，并根据 redirect 参数返回目标页面。 */
async function handleSubmit(): Promise<void> {
  if (!formRef.value || loading.value) return

  try {
    await formRef.value.validate()
  } catch {
    return
  }

  loading.value = true
  let tokenReceived = false
  try {
    const result = await login({ username: form.username, password: form.password })
    if (!result.token) throw new Error('登录接口未返回 token')
    authStore.setAccessToken(result.token)
    tokenReceived = true
    const user = result.user || await getCurrentUser()
    authStore.setCurrentUser(user)
    ElMessage.success('登录成功')

    const redirect = route.query.redirect
    const target = typeof redirect === 'string' && redirect.startsWith('/') && !redirect.startsWith('//')
      ? redirect
      : '/'
    await router.replace(target)
  } catch (error) {
    if (tokenReceived) authStore.clearAuth()
    ElMessage.error(getErrorMessage(error))
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  position: relative;
  display: grid;
  min-height: 100vh;
  place-items: center;
  overflow: hidden;
  padding: 36px 20px;
  background: radial-gradient(ellipse at 50% 0%, #102b40 0%, #071827 50%, #050f1b 100%)
}

.login-glow {
  position: absolute;
  width: 380px;
  height: 380px;
  border-radius: 50%;
  filter: blur(100px);
  opacity: .16;
  pointer-events: none
}

.login-glow-left {
  left: -180px;
  top: 18%;
  background: #11b9d5
}

.login-glow-right {
  right: -150px;
  bottom: 5%;
  background: #435dff
}

.login-shell {
  position: relative;
  z-index: 1;
  width: min(100%, 440px)
}

.login-brand {
  display: flex;
  align-items: center;
  gap: 13px;
  margin: 0 0 27px 4px
}

.brand-icon {
  display: flex;
  align-items: flex-end;
  gap: 3px;
  width: 36px;
  height: 36px;
  padding: 7px;
  border: 1px solid #35cbe566;
  border-radius: 10px;
  background: #0d2638;
  box-shadow: 0 0 22px #20d6ea22
}

.brand-icon span {
  flex: 1;
  border-radius: 2px 2px 1px 1px;
  background: #24d2e5
}

.brand-icon span:nth-child(1) {
  height: 42%;
  opacity: .65
}

.brand-icon span:nth-child(2) {
  height: 70%;
  opacity: .82
}

.brand-icon span:nth-child(3) {
  height: 100%
}

.login-brand strong {
  display: block;
  color: #e9f7fb;
  font: 700 14px 'DM Mono', monospace;
  letter-spacing: .17em
}

.login-brand strong span {
  color: #38d5e6
}

.login-brand small {
  display: block;
  margin-top: 4px;
  color: #65899c;
  font: 9px 'DM Mono', monospace;
  letter-spacing: .16em
}

.login-card {
  padding: 38px 40px 29px;
  border: 1px solid #4b9bb433;
  border-radius: 9px;
  background: linear-gradient(145deg, rgba(17, 43, 61, .94), rgba(8, 25, 39, .94));
  box-shadow: 0 25px 80px #0005, inset 0 1px #a5eaff0d;
  backdrop-filter: blur(18px)
}

.login-heading {
  margin-bottom: 29px
}

.eyebrow {
  color: #31ccdf;
  font: 11px 'DM Mono', monospace;
  letter-spacing: .2em
}

.login-heading h1 {
  margin: 12px 0 7px;
  color: #e9f7fb;
  font-size: 27px;
  letter-spacing: .12em
}

.login-heading p {
  margin: 0;
  color: #7e9aa9;
  font-size: 13px
}

.login-card :deep(.el-form-item__label) {
  padding-bottom: 8px;
  color: #aac0cc;
  font-size: 12px
}

.login-card :deep(.el-input__wrapper) {
  height: 44px;
  border: 1px solid #315264;
  background: #071a29;
  box-shadow: none
}

.login-card :deep(.el-input__wrapper.is-focus) {
  border-color: #20c9df;
  box-shadow: 0 0 0 1px #20c9df33
}

.login-card :deep(.el-input__inner) {
  color: #e7f4fa
}

.login-card :deep(.el-input__inner::placeholder) {
  color: #587383
}

.login-card :deep(.el-input__prefix-inner) {
  color: #5a8294
}

.input-prefix {
  width: 22px;
  color: #5a8294;
  font: 10px 'DM Mono', monospace;
  letter-spacing: .04em
}

.login-submit {
  width: 100%;
  height: 46px;
  margin-top: 8px;
  border: 0;
  background: linear-gradient(100deg, #17b9d2, #3189e8);
  font-weight: 600;
  letter-spacing: .2em;
  box-shadow: 0 8px 24px #168ab344
}

.submit-arrow {
  margin-left: 8px;
  font-size: 18px
}

.login-security {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  margin-top: 23px;
  color: #638091;
  font: 9px 'DM Mono', monospace;
  letter-spacing: .06em
}

.login-security i {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #31d7a8;
  box-shadow: 0 0 8px #31d7a8
}

.login-footer {
  display: flex;
  justify-content: space-between;
  margin: 20px 4px 0;
  color: #557283;
  font: 9px 'DM Mono', monospace;
  letter-spacing: .07em
}

@media(max-width:480px) {
  .login-card {
    padding: 30px 24px 25px
  }

  .login-heading h1 {
    font-size: 24px
  }

  .login-footer {
    font-size: 8px
  }
}
</style>
