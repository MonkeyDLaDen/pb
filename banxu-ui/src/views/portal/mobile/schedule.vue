<template>
  <div class="mobile-page">
    <header class="mobile-head">
      <div>
        <p>班序用户端</p>
        <h1>我的值班表</h1>
        <span>{{ weekStart }} 至 {{ weekEnd }}</span>
      </div>
      <div class="week-actions">
        <el-button text :icon="ArrowLeft" @click="prevWeek">上一周</el-button>
        <el-button text @click="nextWeek">下一周<el-icon class="el-icon--right"><ArrowRight /></el-icon></el-button>
      </div>
    </header>

    <section v-loading="loading" class="schedule-list">
      <article v-for="row in rows" :key="row.id" class="day-card">
        <div class="card-top">
          <strong>{{ row.dutyDate }}</strong>
          <el-tag :type="tagType(row.dateType)" effect="light">{{ dateTypeLabel(row.dateType) }}</el-tag>
        </div>
        <div class="duty-line">
          <span>{{ row.dutyType === 'weekend' ? '周末值班' : '常规值班' }}</span>
          <b>{{ row.memberId || '待安排' }}</b>
        </div>
        <div class="meta-line">角色：{{ row.roleId || '不分角色' }}</div>
        <div class="actions">
          <el-button size="small" @click="leave(row)">请假</el-button>
          <el-button size="small" type="primary" plain @click="swap(row)">调班</el-button>
        </div>
      </article>
      <el-empty v-if="!loading && rows.length === 0" description="本周暂无已发布值班安排" />
    </section>
  </div>
</template>

<script setup lang="ts">
import { ArrowLeft, ArrowRight } from '@element-plus/icons-vue';
import { portalLeave, portalSwap, portalWeekSchedule } from '@/api/portal';

const monday = (date = new Date()) => {
  const d = new Date(date);
  const day = d.getDay() || 7;
  d.setDate(d.getDate() - day + 1);
  return d.toISOString().slice(0, 10);
};

const shift = (value: string, days: number) => {
  const d = new Date(value);
  d.setDate(d.getDate() + days);
  return d.toISOString().slice(0, 10);
};

const rows = ref<any[]>([]);
const loading = ref(false);
const weekStart = ref(monday());
const weekEnd = computed(() => shift(weekStart.value, 6));

const dateTypeLabel = (value: string) => {
  const map: Record<string, string> = { workday: '工作日', weekend: '周末', holiday: '节假日' };
  return map[value] || value || '-';
};

const tagType = (value: string) => {
  if (value === 'holiday') return 'warning';
  if (value === 'weekend') return 'info';
  return 'primary';
};

const getList = async () => {
  loading.value = true;
  try {
    const res: any = await portalWeekSchedule(weekStart.value);
    rows.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const prevWeek = () => {
  weekStart.value = shift(weekStart.value, -7);
  getList();
};

const nextWeek = () => {
  weekStart.value = shift(weekStart.value, 7);
  getList();
};

const leave = async (row: any) => {
  await portalLeave({ scheduleItemId: row.id, leaveDate: row.dutyDate, reason: '用户端申请请假' });
  ElMessage.success('请假申请已提交');
};

const swap = async (row: any) => {
  await portalSwap({ scheduleItemId: row.id, toMemberId: row.memberId, reason: '用户端申请调班' });
  ElMessage.success('调班申请已提交');
};

onMounted(getList);
</script>

<style scoped>
.mobile-page {
  min-height: 100vh;
  padding: 16px;
  background: #f5f7fb;
}

.mobile-head {
  padding: 14px 2px 16px;
}

p {
  margin: 0 0 6px;
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

h1 {
  margin: 0 0 8px;
  color: #0f172a;
  font-size: 26px;
  letter-spacing: 0;
}

.mobile-head span {
  color: #64748b;
  font-size: 13px;
}

.week-actions {
  display: flex;
  justify-content: space-between;
  margin-top: 14px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: #fff;
}

.schedule-list {
  min-height: 220px;
}

.day-card {
  margin-bottom: 10px;
  padding: 14px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: #fff;
  box-shadow: 0 8px 22px rgba(15, 23, 42, 0.06);
}

.card-top,
.duty-line,
.actions {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
}

.card-top strong {
  color: #0f172a;
  font-size: 16px;
}

.duty-line {
  margin-top: 12px;
  color: #475569;
}

.duty-line b {
  color: #111827;
  font-size: 18px;
}

.meta-line {
  margin-top: 8px;
  color: #64748b;
  font-size: 13px;
}

.actions {
  justify-content: flex-end;
  margin-top: 14px;
}
</style>
