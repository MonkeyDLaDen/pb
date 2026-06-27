<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb-[10px]">
      <el-form :inline="true">
        <el-form-item label="年份"><el-input-number v-model="yearValue" :min="2020" /></el-form-item>
        <el-form-item><el-button type="primary" icon="Refresh" @click="sync">联网同步节假日</el-button></el-form-item>
      </el-form>
    </el-card>
    <el-card shadow="hover">
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="dutyDate" label="日期" />
        <el-table-column prop="dateType" label="日期类型" />
        <el-table-column prop="sourceType" label="来源" />
        <el-table-column prop="manualOverride" label="人工覆盖" />
        <el-table-column prop="remark" label="说明" />
      </el-table>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { dutyList, syncHoliday } from '@/api/duty';
const yearValue = ref(new Date().getFullYear()); const loading = ref(false); const rows = ref<any[]>([]);
const getList = async () => { loading.value = true; const res: any = await dutyList('calendar', { yearValue: yearValue.value, pageNum: 1, pageSize: 400 }); rows.value = res.rows || []; loading.value = false; };
const sync = async () => { await syncHoliday(yearValue.value); getList(); };
onMounted(getList);
</script>
