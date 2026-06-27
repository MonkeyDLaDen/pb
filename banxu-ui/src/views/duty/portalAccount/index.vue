<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><el-button type="primary" plain icon="Plus" @click="openAdd">创建用户端账号</el-button></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column prop="memberId" label="绑定值班人员ID" />
        <el-table-column prop="username" label="登录账号" />
        <el-table-column prop="status" label="状态" />
        <el-table-column prop="lastLoginTime" label="最后登录" />
        <el-table-column label="操作" width="120"><template #default="{ row }"><el-button link type="primary" @click="openEdit(row)">编辑</el-button></template></el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialog" title="用户端账号" width="520px">
      <el-form :model="form" label-width="120px">
        <el-form-item label="值班人员ID"><el-input v-model="form.memberId" /></el-form-item>
        <el-form-item label="账号"><el-input v-model="form.username" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" type="password" show-password /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio value="0">正常</el-radio><el-radio value="1">停用</el-radio></el-radio-group></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialog = false">取消</el-button><el-button type="primary" @click="submit">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { dutyAdd, dutyList, dutyUpdate } from '@/api/duty';
const loading = ref(false); const dialog = ref(false); const rows = ref<any[]>([]); const form = ref<any>({});
const getList = async () => { loading.value = true; const res: any = await dutyList('portalAccount', { pageNum: 1, pageSize: 100 }); rows.value = res.rows || []; loading.value = false; };
const openAdd = () => { form.value = { status: '0' }; dialog.value = true; };
const openEdit = (row: any) => { form.value = { ...row, password: '' }; dialog.value = true; };
const submit = async () => { form.value.id ? await dutyUpdate('portalAccount', form.value) : await dutyAdd('portalAccount', form.value); dialog.value = false; getList(); };
onMounted(getList);
</script>
