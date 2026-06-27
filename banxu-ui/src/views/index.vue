<template>
  <div class="app-container home">
    <section class="hero">
      <div>
        <p class="eyebrow">Banxu Duty Scheduling</p>
        <h1>班序</h1>
        <p class="summary">面向企业和单位内部值班场景的多租户排班系统，覆盖规则配置、节假日同步、排班审核、用户端周视图和请假调班。</p>
      </div>
      <div class="hero-metrics">
        <div>
          <strong>多租户</strong>
          <span>规则隔离</span>
        </div>
        <div>
          <strong>双统计</strong>
          <span>常规 / 周末</span>
        </div>
        <div>
          <strong>双端</strong>
          <span>PC / 移动</span>
        </div>
      </div>
    </section>

    <el-row :gutter="16" class="feature-grid">
      <el-col :xs="24" :md="8" v-for="item in features" :key="item.title">
        <el-card shadow="never" class="feature-card">
          <h3>{{ item.title }}</h3>
          <p>{{ item.desc }}</p>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Index" lang="ts">
const features = [
  { title: '规则可配置', desc: '每个租户可维护自己的值班角色、规则模板和生成策略。' },
  { title: '节假日联网同步', desc: '年度同步中国大陆法定节假日和调休工作日，本地缓存可人工修正。' },
  { title: '用户端独立登录', desc: '参与值班人员通过独立账号查看已发布周排班，并提交请假或调班。' }
];
</script>

<style lang="scss" scoped>
.home {
  color: #0f172a;
}

.hero {
  min-height: 260px;
  display: grid;
  grid-template-columns: minmax(0, 1fr) 360px;
  align-items: end;
  gap: 32px;
  padding: 34px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background:
    radial-gradient(circle at 86% 12%, rgba(37, 99, 235, 0.12), transparent 28%),
    linear-gradient(135deg, #ffffff 0%, #f8fbff 100%);
  box-shadow: 0 16px 40px rgba(15, 23, 42, 0.06);
}

.eyebrow {
  margin: 0 0 10px;
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

h1 {
  margin: 0;
  font-size: 42px;
  line-height: 1.1;
  letter-spacing: 0;
}

.summary {
  max-width: 680px;
  margin: 16px 0 0;
  color: #64748b;
  font-size: 16px;
  line-height: 1.8;
}

.hero-metrics {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
}

.hero-metrics div,
.feature-card {
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: #fff;
}

.hero-metrics div {
  padding: 16px;
}

.hero-metrics strong {
  display: block;
  font-size: 18px;
}

.hero-metrics span,
.feature-card p {
  color: #64748b;
}

.feature-grid {
  margin-top: 16px;
}

.feature-card {
  min-height: 142px;
}

.feature-card h3 {
  margin: 0 0 10px;
  font-size: 18px;
}

.feature-card p {
  margin: 0;
  line-height: 1.7;
}

@media (max-width: 980px) {
  .hero {
    grid-template-columns: 1fr;
    padding: 24px;
  }

  .hero-metrics {
    grid-template-columns: 1fr;
  }
}
</style>
