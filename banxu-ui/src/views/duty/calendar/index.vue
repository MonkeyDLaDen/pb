<template>
  <div class="p-2 duty-calendar">
    <el-card shadow="hover" class="mb-[10px]">
      <el-form :inline="true">
        <el-form-item label="任务ID"><el-input v-model="query.taskId" clearable /></el-form-item>
        <el-form-item><el-button type="primary" icon="Search" @click="getList">查询</el-button></el-form-item>
      </el-form>
    </el-card>
    <el-card shadow="hover">
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="dutyDate" label="日期" />
        <el-table-column prop="dateType" label="日期类型" />
        <el-table-column prop="dutyType" label="值班类型" />
        <el-table-column prop="roleId" label="角色ID" />
        <el-table-column prop="memberId" label="值班人员ID" />
        <el-table-column prop="conflictReason" label="冲突说明" />
      </el-table>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { listScheduleItems } from '@/api/duty';
const loading = ref(false); const rows = ref<any[]>([]); const query = reactive({ taskId: '' });
const getList = async () => { loading.value = true; const res: any = await listScheduleItems({ ...query, pageNum: 1, pageSize: 200 }); rows.value = res.rows || []; loading.value = false; };
onMounted(getList);
</script>
