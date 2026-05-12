<template>
  <div class="report-container">
    <div class="report-header">
      <h2 class="report-title">资产管理统计报表</h2>
      <div class="filter-bar">
        <el-radio-group v-model="dateType" @change="handleDateTypeChange">
          <el-radio-button label="day">按日</el-radio-button>
          <el-radio-button label="month">按月</el-radio-button>
          <el-radio-button label="year">按年</el-radio-button>
        </el-radio-group>
        <el-date-picker
          v-model="startDate"
          :type="pickerType"
          value-format="YYYY-MM-DD"
          placeholder="开始日期"
          @change="loadData"
        />
        <el-date-picker
          v-model="endDate"
          :type="pickerType"
          value-format="YYYY-MM-DD"
          placeholder="结束日期"
          @change="loadData"
        />
        <el-button type="primary" @click="loadData">查询</el-button>
      </div>
    </div>

    <div class="stats-row">
      <div class="stat-card income-card">
        <div class="stat-icon">
          <el-icon><TrendCharts /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-label">总收入金额</div>
          <div class="stat-value">¥{{ formatNumber(reportData.totalIncome) }}</div>
        </div>
      </div>
      <div class="stat-card expense-card">
        <div class="stat-icon">
          <el-icon><Money /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-label">总支出金额</div>
          <div class="stat-value">¥{{ formatNumber(reportData.totalExpense) }}</div>
        </div>
      </div>
    </div>

    <div class="charts-row">
      <div class="chart-card">
        <div class="chart-title">收入分布饼图</div>
        <div ref="incomePieRef" class="chart-box"></div>
      </div>
      <div class="chart-card">
        <div class="chart-title">支出分布饼图</div>
        <div ref="expensePieRef" class="chart-box"></div>
      </div>
    </div>

    <div class="chart-card full-width">
      <div class="chart-title">收入支出对比折线图</div>
      <div ref="lineRef" class="chart-box line-chart-box"></div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, nextTick, computed, watch } from 'vue'
import * as echarts from 'echarts'
import request from '@/utils/request'

const dateType = ref('day')
const startDate = ref('')
const endDate = ref('')
const incomePieRef = ref(null)
const expensePieRef = ref(null)
const lineRef = ref(null)

let incomePieChart = null
let expensePieChart = null
let lineChart = null

const reportData = reactive({
  totalIncome: 0,
  totalExpense: 0,
  incomePie: [],
  expensePie: [],
  lineData: []
})

const pickerType = computed(() => {
  if (dateType.value === 'year') return 'year'
  if (dateType.value === 'month') return 'month'
  return 'date'
})

function formatNumber(num) {
  if (num == null) return '0.00'
  return Number(num).toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function getDefaultDates() {
  const now = new Date()
  if (dateType.value === 'year') {
    const year = now.getFullYear()
    startDate.value = `${year}-01-01`
    endDate.value = `${year}-12-31`
  } else if (dateType.value === 'month') {
    const year = now.getFullYear()
    const month = String(now.getMonth() + 1).padStart(2, '0')
    const lastDay = new Date(year, now.getMonth() + 1, 0).getDate()
    startDate.value = `${year}-${month}-01`
    endDate.value = `${year}-${month}-${String(lastDay).padStart(2, '0')}`
  } else {
    const today = now.toISOString().split('T')[0]
    startDate.value = today
    endDate.value = today
  }
}

async function loadData() {
  const res = await request.get('/report/data', {
    params: {
      dateType: dateType.value,
      startDate: startDate.value,
      endDate: endDate.value
    }
  })
  const data = res.data || {}
  reportData.totalIncome = data.totalIncome || 0
  reportData.totalExpense = data.totalExpense || 0
  reportData.incomePie = data.incomePie || []
  reportData.expensePie = data.expensePie || []
  reportData.lineData = data.lineData || []
  
  await nextTick()
  initCharts()
}

function handleDateTypeChange() {
  getDefaultDates()
  loadData()
}

function initCharts() {
  initIncomePie()
  initExpensePie()
  initLineChart()
}

function initIncomePie() {
  if (!incomePieRef.value) return
  if (incomePieChart) {
    incomePieChart.dispose()
  }
  incomePieChart = echarts.init(incomePieRef.value)
  
  const incomeColors = ['#67C23A', '#409EFF', '#E6A23C', '#909399', '#79bbff']
  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{b}: ¥{c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      right: '5%',
      top: 'center',
      textStyle: { color: '#fff' }
    },
    series: [
      {
        name: '收入分布',
        type: 'pie',
        radius: ['40%', '70%'],
        center: ['40%', '50%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#001529',
          borderWidth: 2
        },
        label: {
          show: true,
          color: '#fff',
          formatter: '{b}'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: 16,
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: true,
          lineStyle: { color: '#fff' }
        },
        data: reportData.incomePie.map((item, index) => ({
          name: item.name,
          value: item.value,
          itemStyle: { color: incomeColors[index % incomeColors.length] }
        }))
      }
    ]
  }
  incomePieChart.setOption(option)
}

function initExpensePie() {
  if (!expensePieRef.value) return
  if (expensePieChart) {
    expensePieChart.dispose()
  }
  expensePieChart = echarts.init(expensePieRef.value)
  
  const expenseColors = ['#F56C6C', '#E6A23C', '#F56C6C', '#909399', '#409EFF', '#67C23A', '#79bbff', '#f78989', '#eb9e9e']
  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{b}: ¥{c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      right: '5%',
      top: 'center',
      textStyle: { color: '#fff' }
    },
    series: [
      {
        name: '支出分布',
        type: 'pie',
        radius: ['40%', '70%'],
        center: ['40%', '50%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#001529',
          borderWidth: 2
        },
        label: {
          show: true,
          color: '#fff',
          formatter: '{b}'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: 16,
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: true,
          lineStyle: { color: '#fff' }
        },
        data: reportData.expensePie.map((item, index) => ({
          name: item.name,
          value: item.value,
          itemStyle: { color: expenseColors[index % expenseColors.length] }
        }))
      }
    ]
  }
  expensePieChart.setOption(option)
}

function initLineChart() {
  if (!lineRef.value) return
  if (lineChart) {
    lineChart.dispose()
  }
  lineChart = echarts.init(lineRef.value)
  
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      formatter: function(params) {
        let result = params[0].axisValue + '<br/>'
        params.forEach(param => {
          result += `${param.marker}${param.seriesName}: ¥${param.value}<br/>`
        })
        return result
      }
    },
    legend: {
      data: ['收入', '支出'],
      textStyle: { color: '#fff' }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: reportData.lineData.map(item => item.name),
      axisLine: { lineStyle: { color: '#304156' } },
      axisLabel: { color: '#fff' }
    },
    yAxis: {
      type: 'value',
      axisLine: { lineStyle: { color: '#304156' } },
      axisLabel: { 
        color: '#fff',
        formatter: '¥{value}'
      },
      splitLine: { lineStyle: { color: '#304156', type: 'dashed' } }
    },
    series: [
      {
        name: '收入',
        type: 'line',
        smooth: true,
        symbol: 'circle',
        symbolSize: 8,
        lineStyle: { color: '#67C23A', width: 3 },
        itemStyle: { color: '#67C23A' },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
            { offset: 1, color: 'rgba(103, 194, 58, 0.05)' }
          ])
        },
        data: reportData.lineData.map(item => item.income || 0)
      },
      {
        name: '支出',
        type: 'line',
        smooth: true,
        symbol: 'circle',
        symbolSize: 8,
        lineStyle: { color: '#F56C6C', width: 3 },
        itemStyle: { color: '#F56C6C' },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(245, 108, 108, 0.3)' },
            { offset: 1, color: 'rgba(245, 108, 108, 0.05)' }
          ])
        },
        data: reportData.lineData.map(item => item.expense || 0)
      }
    ]
  }
  lineChart.setOption(option)
}

function handleResize() {
  incomePieChart && incomePieChart.resize()
  expensePieChart && expensePieChart.resize()
  lineChart && lineChart.resize()
}

onMounted(() => {
  getDefaultDates()
  loadData()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  incomePieChart && incomePieChart.dispose()
  expensePieChart && expensePieChart.dispose()
  lineChart && lineChart.dispose()
})
</script>

<style scoped>
.report-container {
  min-height: calc(100vh - 140px);
  background: linear-gradient(135deg, #0f1c33 0%, #001529 100%);
  padding: 20px;
  border-radius: 8px;
}

.report-header {
  text-align: center;
  margin-bottom: 25px;
}

.report-title {
  color: #fff;
  font-size: 28px;
  font-weight: bold;
  margin-bottom: 15px;
  text-shadow: 0 0 20px rgba(64, 158, 255, 0.5);
}

.filter-bar {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 15px;
}

.stats-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  flex: 1;
  background: linear-gradient(135deg, #1a2a45 0%, #001529 100%);
  border-radius: 12px;
  padding: 25px;
  display: flex;
  align-items: center;
  border: 1px solid #304156;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
}

.income-card {
  border-left: 4px solid #67C23A;
}

.expense-card {
  border-left: 4px solid #F56C6C;
}

.stat-icon {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 35px;
  background: rgba(64, 158, 255, 0.15);
  color: #409EFF;
  margin-right: 25px;
}

.income-card .stat-icon {
  background: rgba(103, 194, 58, 0.15);
  color: #67C23A;
}

.expense-card .stat-icon {
  background: rgba(245, 108, 108, 0.15);
  color: #F56C6C;
}

.stat-content {
  flex: 1;
}

.stat-label {
  color: #909399;
  font-size: 16px;
  margin-bottom: 10px;
}

.stat-value {
  color: #fff;
  font-size: 36px;
  font-weight: bold;
  letter-spacing: 2px;
}

.charts-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  flex: 1;
  background: linear-gradient(135deg, #1a2a45 0%, #001529 100%);
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #304156;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
}

.full-width {
  width: 100%;
}

.chart-title {
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 15px;
  padding-left: 15px;
  border-left: 3px solid #409EFF;
}

.chart-box {
  height: 350px;
}

.line-chart-box {
  height: 400px;
}
</style>
