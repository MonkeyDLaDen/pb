<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <el-button type="primary" plain icon="Plus" @click="openAdd">新增规则模板</el-button>
      </template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="ruleName" label="规则名称" />
        <el-table-column label="工作日/节假日"><template #default>每角色至少 1 人</template></el-table-column>
        <el-table-column prop="weekendRequiredCount" label="周末人数" width="100" />
        <el-table-column label="统计方式"><template #default>常规/周末分开统计</template></el-table-column>
        <el-table-column prop="status" label="状态" width="90" />
        <el-table-column label="操作" width="120"><template #default="{ row }"><el-button link type="primary" icon="Edit" @click="openEdit(row)">编辑</el-button></template></el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialog" title="排班规则模板" width="680px">
      <el-form :model="form" label-width="150px">
        <el-form-item label="规则名称"><el-input v-model="form.ruleName" /></el-form-item>
        <el-form-item label="周末值班人数"><el-input-number v-model="form.weekendRequiredCount" :min="1" /></el-form-item>
        <el-form-item label="常规/周末分开统计"><el-switch v-model="form.separateWeekendStat" :active-value="1" :inactive-value="0" /></el-form-item>
        <el-form-item label="同周尽量不重复"><el-switch v-model="form.avoidSameWeekRepeat" :active-value="1" :inactive-value="0" /></el-form-item>
        <el-form-item label="人员不足策略"><el-select v-model="form.conflictPolicy"><el-option label="允许生成并标记冲突" value="mark" /></el-select></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio value="0">正常</el-radio><el-radio value="1">停用</el-radio></el-radio-group></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialog = false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { dutyAdd, dutyList, dutyUpdate } from '@/api/duty';
const loading = ref(false);
const dialog = ref(false);
const rows = ref<any[]>([]);
const form = ref<any>({});
const getList = async () => { loading.value = true; const res: any = await dutyList('rule', { pageNum: 1, pageSize: 100 }); rows.value = res.rows || []; loading.value = false; };
const openAdd = () => { form.value = { status: '0', weekendRequiredCount: 1, separateWeekendStat: 1, avoidSameWeekRepeat: 1, conflictPolicy: 'mark' }; dialog.value = true; };
const openEdit = (row: any) => { form.value = { ...row }; dialog.value = true; };
const submit = async () => { form.value.id ? await dutyUpdate('rule', form.value) : await dutyAdd('rule', form.value); dialog.value = false; getList(); };
onMounted(getList);
</script>
