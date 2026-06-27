<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>排班审核</template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="groupId" label="排班组" />
        <el-table-column prop="startDate" label="开始日期" />
        <el-table-column prop="endDate" label="结束日期" />
        <el-table-column prop="taskStatus" label="状态" />
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-button link type="success" @click="approve(row)">通过</el-button>
            <el-button link type="danger" @click="reject(row)">驳回</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { approveSchedule, dutyList, rejectSchedule } from '@/api/duty';
const loading = ref(false); const rows = ref<any[]>([]);
const getList = async () => { loading.value = true; const res: any = await dutyList('schedule', { pageNum: 1, pageSize: 100, taskStatus: 'pending' }); rows.value = res.rows || []; loading.value = false; };
const approve = async (row: any) => { await approveSchedule(row.id); getList(); };
const reject = async (row: any) => { await rejectSchedule(row.id, '请调整后重新提交'); getList(); };
onMounted(getList);
</script>
