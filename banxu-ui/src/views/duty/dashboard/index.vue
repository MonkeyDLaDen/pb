<template>
  <div class="duty-page dashboard">
    <div class="duty-toolbar">
      <div>
        <h2 class="duty-title">值班看板</h2>
        <p class="duty-subtitle">聚合排班任务、请假调班和冲突提醒，帮助管理员快速进入处理。</p>
      </div>
    </div>

    <el-row :gutter="14" class="metric-row">
      <el-col :xs="24" :sm="12" :lg="6" v-for="card in cards" :key="card.label">
        <el-card shadow="never" class="metric-card">
          <span>{{ card.label }}</span>
          <strong>{{ card.value }}</strong>
          <p>{{ card.hint }}</p>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="never" class="overview-card">
      <template #header>
        <div class="card-header">
          <span>今日与本周值班概览</span>
          <el-tag effect="light">待接入实时数据</el-tag>
        </div>
      </template>
      <el-empty description="选择排班任务后，可在排班日历查看详细值班安排" />
    </el-card>
  </div>
</template>

<script setup lang="ts">
const cards = [
  { label: '待审核排班', value: 0, hint: '草稿提交后的审核任务' },
  { label: '待处理请假', value: 0, hint: '用户端或后台提交' },
  { label: '待处理调班', value: 0, hint: '需要管理员确认' },
  { label: '排班冲突', value: 0, hint: '人员不足或规则冲突' }
];
</script>

<style scoped>
.metric-row {
  margin-bottom: 14px;
}

.metric-card {
  min-height: 128px;
  border: 1px solid #e2e8f0;
}

.metric-card span {
  color: #64748b;
  font-size: 13px;
}

.metric-card strong {
  display: block;
  margin-top: 10px;
  color: #0f172a;
  font-size: 30px;
  line-height: 1;
}

.metric-card p {
  margin: 12px 0 0;
  color: #94a3b8;
  font-size: 12px;
}

.overview-card {
  border: 1px solid #e2e8f0;
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  font-weight: 700;
}
</style>
