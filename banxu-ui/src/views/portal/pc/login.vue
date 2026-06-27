<template>
  <div class="portal-login">
    <section class="brand-panel">
      <div class="brand-mark">班序</div>
      <p class="eyebrow">值班用户端</p>
      <h1>按周查看值班安排，清楚知道下一次是谁在岗。</h1>
      <p class="intro">独立账号登录，仅展示已发布排班和个人请假、调班事项。</p>
    </section>

    <el-card class="login-card" shadow="never">
      <div class="card-head">
        <h2>登录班序</h2>
        <span>PC 端</span>
      </div>
      <el-form :model="form" label-position="top" @submit.prevent>
        <el-form-item label="租户编号">
          <el-input v-model="form.tenantId" size="large" placeholder="请输入租户编号" />
        </el-form-item>
        <el-form-item label="账号">
          <el-input v-model="form.username" size="large" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" size="large" placeholder="请输入密码" type="password" show-password @keyup.enter="login" />
        </el-form-item>
        <el-button type="primary" size="large" class="submit" :loading="loading" @click="login">登录</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { portalLogin, setPortalToken } from '@/api/portal';

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const form = reactive({ tenantId: '000000', username: '', password: '' });

const login = async () => {
  loading.value = true;
  try {
    const res: any = await portalLogin(form);
    setPortalToken(res.data.access_token);
    await router.push((route.query.redirect as string) || '/portal/pc/schedule');
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.portal-login {
  min-height: 100vh;
  display: grid;
  grid-template-columns: minmax(360px, 520px) minmax(360px, 440px);
  align-items: center;
  justify-content: center;
  gap: 56px;
  padding: 48px;
  background:
    radial-gradient(circle at 18% 18%, rgba(37, 99, 235, 0.12), transparent 30%),
    linear-gradient(135deg, #f8fafc 0%, #eef4ff 52%, #f7faf9 100%);
}

.brand-panel {
  max-width: 520px;
}

.brand-mark {
  width: 64px;
  height: 64px;
  display: grid;
  place-items: center;
  border-radius: 8px;
  color: #fff;
  background: #1d4ed8;
  font-size: 20px;
  font-weight: 700;
  letter-spacing: 0;
  box-shadow: 0 16px 36px rgba(29, 78, 216, 0.22);
}

.eyebrow {
  margin: 28px 0 10px;
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

h1 {
  margin: 0;
  color: #111827;
  font-size: 38px;
  line-height: 1.18;
  font-weight: 700;
  letter-spacing: 0;
}

.intro {
  margin: 18px 0 0;
  color: #64748b;
  font-size: 16px;
  line-height: 1.8;
}

.login-card {
  width: 420px;
  border: 1px solid rgba(148, 163, 184, 0.28);
  border-radius: 8px;
  background: rgba(255, 255, 255, 0.92);
  box-shadow: 0 24px 70px rgba(15, 23, 42, 0.12);
}

.card-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
}

h2 {
  margin: 0;
  color: #0f172a;
  font-size: 24px;
}

.card-head span {
  color: #64748b;
  font-size: 13px;
}

.submit {
  width: 100%;
  margin-top: 6px;
}

@media (max-width: 860px) {
  .portal-login {
    grid-template-columns: 1fr;
    gap: 28px;
    padding: 28px;
  }

  .login-card {
    width: 100%;
  }

  h1 {
    font-size: 30px;
  }
}
</style>
