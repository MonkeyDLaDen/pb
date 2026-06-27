<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><el-button type="primary" plain icon="Plus" @click="openAdd">新建排班任务</el-button></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="groupId" label="排班组" />
        <el-table-column prop="ruleId" label="规则模板" />
        <el-table-column prop="startDate" label="开始日期" />
        <el-table-column prop="endDate" label="结束日期" />
        <el-table-column prop="taskStatus" label="状态" />
        <el-table-column label="操作" width="260">
          <template #default="{ row }">
            <el-button link type="primary" @click="generate(row)">生成</el-button>
            <el-button link type="primary" @click="submitTask(row)">提交审核</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialog" title="排班任务" width="620px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="排班组ID"><el-input v-model="form.groupId" /></el-form-item>
        <el-form-item label="规则模板ID"><el-input v-model="form.ruleId" /></el-form-item>
        <el-form-item label="日期范围"><el-date-picker v-model="dateRange" type="daterange" value-format="YYYY-MM-DD" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialog = false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { dutyAdd, dutyList, generateSchedule, submitSchedule } from '@/api/duty';
const loading = ref(false); const dialog = ref(false); const rows = ref<any[]>([]); const form = ref<any>({}); const dateRange = ref<string[]>([]);
const getList = async () => { loading.value = true; const res: any = await dutyList('schedule', { pageNum: 1, pageSize: 100 }); rows.value = res.rows || []; loading.value = false; };
const openAdd = () => { form.value = {}; dateRange.value = []; dialog.value = true; };
const submit = async () => { form.value.startDate = dateRange.value[0]; form.value.endDate = dateRange.value[1]; await dutyAdd('schedule', form.value); dialog.value = false; getList(); };
const generate = async (row: any) => { await generateSchedule(row.id); getList(); };
const submitTask = async (row: any) => { await submitSchedule(row.id); getList(); };
onMounted(getList);
</script>
