<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb-[10px]">
      <el-form :inline="true" :model="queryParams">
        <el-form-item label="角色名称"><el-input v-model="queryParams.roleName" clearable /></el-form-item>
        <el-form-item><el-button type="primary" icon="Search" @click="getList">搜索</el-button></el-form-item>
      </el-form>
    </el-card>
    <el-card shadow="hover">
      <template #header><el-button type="primary" plain icon="Plus" @click="openAdd">新增</el-button></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="roleName" label="值班角色" />
        <el-table-column prop="roleCode" label="角色编码" />
        <el-table-column prop="roleSort" label="排序" width="90" />
        <el-table-column prop="status" label="状态" width="90" />
        <el-table-column label="操作" width="130">
          <template #default="{ row }"><el-button link type="primary" icon="Edit" @click="openEdit(row)">编辑</el-button></template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <el-dialog v-model="dialog" title="值班角色" width="520px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="角色名称"><el-input v-model="form.roleName" /></el-form-item>
        <el-form-item label="角色编码"><el-input v-model="form.roleCode" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.roleSort" :min="0" /></el-form-item>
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
const total = ref(0);
const queryParams = reactive({ pageNum: 1, pageSize: 10, roleName: '' });
const form = ref<any>({});
const getList = async () => {
  loading.value = true;
  const res: any = await dutyList('role', queryParams);
  rows.value = res.rows || [];
  total.value = res.total || 0;
  loading.value = false;
};
const openAdd = () => { form.value = { status: '0', roleSort: 0 }; dialog.value = true; };
const openEdit = (row: any) => { form.value = { ...row }; dialog.value = true; };
const submit = async () => { form.value.id ? await dutyUpdate('role', form.value) : await dutyAdd('role', form.value); dialog.value = false; getList(); };
onMounted(getList);
</script>
