<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>
        <span>欢迎使用资产管理系统</span>
      </template>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon income-icon">
                <el-icon><Plus /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-label">总收入</div>
                <div class="stat-value">¥{{ stats.totalIncome || 0 }}</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon expense-icon">
                <el-icon><Minus /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-label">总支出</div>
                <div class="stat-value">¥{{ stats.totalExpense || 0 }}</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon balance-icon">
                <el-icon><Wallet /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-label">结余</div>
                <div class="stat-value">¥{{ balance }}</div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import request from '@/utils/request'

const stats = ref({
  totalIncome: 0,
  totalExpense: 0
})

const balance = computed(() => {
  return (stats.value.totalIncome || 0) - (stats.value.totalExpense || 0)
})

async function loadData() {
  const res = await request.get('/report/data', {
    params: { dateType: 'year' }
  })
  stats.value.totalIncome = res.data.totalIncome || 0
  stats.value.totalExpense = res.data.totalExpense || 0
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.stat-card {
  margin-bottom: 20px;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
  margin-right: 15px;
}

.income-icon {
  background: linear-gradient(135deg, #67C23A, #85ce61);
}

.expense-icon {
  background: linear-gradient(135deg, #F56C6C, #f78989);
}

.balance-icon {
  background: linear-gradient(135deg, #409EFF, #79bbff);
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}
</style>
