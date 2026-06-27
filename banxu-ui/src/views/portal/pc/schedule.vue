<template>
  <div class="portal-page">
    <header class="portal-header">
      <div>
        <p class="eyebrow">班序用户端</p>
        <h1>我的值班表</h1>
      </div>
      <div class="week-switch">
        <el-button :icon="ArrowLeft" @click="prevWeek">上一周</el-button>
        <span>{{ weekRange }}</span>
        <el-button @click="nextWeek">下一周<el-icon class="el-icon--right"><ArrowRight /></el-icon></el-button>
      </div>
    </header>

    <el-card class="schedule-card" shadow="never">
      <el-table v-loading="loading" :data="rows" stripe>
        <el-table-column prop="dutyDate" label="日期" min-width="120" />
        <el-table-column label="日期类型" min-width="110">
          <template #default="{ row }">
            <el-tag :type="tagType(row.dateType)" effect="light">{{ dateTypeLabel(row.dateType) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="值班类型" min-width="110">
          <template #default="{ row }">{{ row.dutyType === 'weekend' ? '周末值班' : '常规值班' }}</template>
        </el-table-column>
        <el-table-column prop="roleId" label="角色" min-width="100" />
        <el-table-column prop="memberId" label="值班人员" min-width="120" />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }">
            <el-tag v-if="row.conflictFlag === '1'" type="danger" effect="light">冲突</el-tag>
            <el-tag v-else type="success" effect="light">已发布</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="leave(row)">请假</el-button>
            <el-button link type="primary" @click="swap(row)">调班</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-if="!loading && rows.length === 0" description="本周暂无已发布值班安排" />
    </el-card>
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

const loading = ref(false);
const rows = ref<any[]>([]);
const weekStart = ref(monday());
const weekRange = computed(() => `${weekStart.value} 至 ${shift(weekStart.value, 6)}`);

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
.portal-page {
  min-height: 100vh;
  padding: 28px;
  background: #f5f7fb;
}

.portal-header {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 20px;
  max-width: 1180px;
  margin: 0 auto 18px;
}

.eyebrow {
  margin: 0 0 6px;
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

h1 {
  margin: 0;
  color: #0f172a;
  font-size: 28px;
  letter-spacing: 0;
}

.week-switch {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #475569;
}

.week-switch span {
  min-width: 190px;
  text-align: center;
  font-weight: 600;
}

.schedule-card {
  max-width: 1180px;
  margin: 0 auto;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
}

@media (max-width: 760px) {
  .portal-page {
    padding: 16px;
  }

  .portal-header {
    align-items: stretch;
    flex-direction: column;
  }

  .week-switch {
    justify-content: space-between;
  }
}
</style>
