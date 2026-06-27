<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><el-button type="primary" plain icon="Plus" @click="openAdd">新增值班人员</el-button></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="userId" label="系统用户ID" />
        <el-table-column prop="deptId" label="部门ID" />
        <el-table-column prop="groupId" label="排班组ID" />
        <el-table-column prop="rotateOrder" label="轮转顺序" />
        <el-table-column prop="status" label="状态" />
        <el-table-column label="操作" width="120"><template #default="{ row }"><el-button link type="primary" icon="Edit" @click="openEdit(row)">编辑</el-button></template></el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialog" title="值班人员" width="560px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="系统用户ID"><el-input v-model="form.userId" /></el-form-item>
        <el-form-item label="部门ID"><el-input v-model="form.deptId" /></el-form-item>
        <el-form-item label="排班组ID"><el-input v-model="form.groupId" /></el-form-item>
        <el-form-item label="轮转顺序"><el-input-number v-model="form.rotateOrder" :min="0" /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio value="0">正常</el-radio><el-radio value="1">停用</el-radio></el-radio-group></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialog = false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { dutyAdd, dutyList, dutyUpdate } from '@/api/duty';
const loading = ref(false); const dialog = ref(false); const rows = ref<any[]>([]); const form = ref<any>({});
const getList = async () => { loading.value = true; const res: any = await dutyList('member', { pageNum: 1, pageSize: 100 }); rows.value = res.rows || []; loading.value = false; };
const openAdd = () => { form.value = { status: '0', rotateOrder: 0 }; dialog.value = true; };
const openEdit = (row: any) => { form.value = { ...row }; dialog.value = true; };
const submit = async () => { form.value.id ? await dutyUpdate('member', form.value) : await dutyAdd('member', form.value); dialog.value = false; getList(); };
onMounted(getList);
</script>
