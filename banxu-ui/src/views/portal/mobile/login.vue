<template>
  <div class="mobile-login">
    <header>
      <div class="brand-mark">班序</div>
      <p>值班用户端</p>
      <h1>查看本周值班</h1>
    </header>

    <el-form :model="form" label-position="top" class="login-form" @submit.prevent>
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
  </div>
</template>

<script setup lang="ts">
import { portalLogin, setPortalToken } from '@/api/portal';

const router = useRouter();
const loading = ref(false);
const form = reactive({ tenantId: '000000', username: '', password: '' });

const login = async () => {
  loading.value = true;
  try {
    const res: any = await portalLogin(form);
    setPortalToken(res.data.access_token);
    await router.push('/portal/mobile/schedule');
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.mobile-login {
  min-height: 100vh;
  padding: 28px 20px;
  display: flex;
  flex-direction: column;
  gap: 28px;
  background: linear-gradient(180deg, #eef4ff 0%, #f8fafc 42%, #ffffff 100%);
}

header {
  padding-top: 18px;
}

.brand-mark {
  width: 54px;
  height: 54px;
  display: grid;
  place-items: center;
  border-radius: 8px;
  color: #fff;
  background: #1d4ed8;
  font-weight: 700;
  box-shadow: 0 14px 28px rgba(29, 78, 216, 0.22);
}

p {
  margin: 22px 0 8px;
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

h1 {
  margin: 0;
  color: #0f172a;
  font-size: 30px;
  line-height: 1.2;
  letter-spacing: 0;
}

.login-form {
  padding: 22px 18px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: rgba(255, 255, 255, 0.92);
  box-shadow: 0 18px 45px rgba(15, 23, 42, 0.1);
}

.submit {
  width: 100%;
}
</style>
