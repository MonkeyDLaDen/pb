<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>值班统计报表</template>
      <el-table border :data="rows">
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="regularCount" label="常规值班次数" />
        <el-table-column prop="weekdayCount" label="工作日次数" />
        <el-table-column prop="holidayCount" label="节假日次数" />
        <el-table-column prop="weekendCount" label="周末值班次数" />
        <el-table-column prop="totalCount" label="总次数" />
      </el-table>
    </el-card>
  </div>
</template>
<script setup lang="ts">
const rows = ref<any[]>([]);
</script>
