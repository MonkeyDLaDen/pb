<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-tabs v-model="tab" @tab-change="getList">
        <el-tab-pane label="请假申请" name="leave" />
        <el-tab-pane label="调班申请" name="swap" />
      </el-tabs>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="id" label="ID" width="90" />
        <el-table-column prop="memberId" label="申请人/原人员" />
        <el-table-column prop="toMemberId" label="接班人" />
        <el-table-column prop="requestSource" label="来源" />
        <el-table-column prop="requestStatus" label="状态" />
        <el-table-column prop="reason" label="原因" />
      </el-table>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { dutyList } from '@/api/duty';
const tab = ref('leave'); const loading = ref(false); const rows = ref<any[]>([]);
const getList = async () => { loading.value = true; const res: any = await dutyList(tab.value, { pageNum: 1, pageSize: 100 }); rows.value = res.rows || []; loading.value = false; };
onMounted(getList);
</script>
