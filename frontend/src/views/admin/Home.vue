<template>
  <div class="admin-home">
    <div class="welcome-card">
      <h2>欢迎使用个人运动健康管理系统</h2>
      <p>当前时间：{{ currentTime }}</p>
    </div>

    <div class="stats-cards">
      <div class="stat-card blue">
        <div class="stat-icon"><i class="el-icon-s-custom"></i></div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.userCount }}</div>
          <div class="stat-label">注册用户</div>
        </div>
      </div>
      <div class="stat-card green">
        <div class="stat-icon"><i class="el-icon-s-flag"></i></div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.sportCount }}</div>
          <div class="stat-label">运动项目</div>
        </div>
      </div>
      <div class="stat-card orange">
        <div class="stat-icon"><i class="el-icon-s-order"></i></div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.recordCount }}</div>
          <div class="stat-label">运动记录</div>
        </div>
      </div>
      <div class="stat-card purple">
        <div class="stat-icon"><i class="el-icon-document"></i></div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.newsCount }}</div>
          <div class="stat-label">健康资讯</div>
        </div>
      </div>
    </div>

    <div class="charts-section">
      <div class="chart-box">
        <h4>用户增长趋势</h4>
        <div ref="userChart" class="chart"></div>
      </div>
      <div class="chart-box">
        <h4>运动类型分布</h4>
        <div ref="sportChart" class="chart"></div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'AdminHome',
  data() {
    return {
      currentTime: '',
      stats: {
        userCount: 0,
        sportCount: 0,
        recordCount: 0,
        newsCount: 0
      },
      userChart: null,
      sportChart: null
    }
  },
  mounted() {
    this.updateTime()
    setInterval(this.updateTime, 1000)
    this.loadStats()
    this.$nextTick(() => {
      this.initCharts()
    })
  },
  beforeDestroy() {
    if (this.userChart) this.userChart.dispose()
    if (this.sportChart) this.sportChart.dispose()
  },
  methods: {
    updateTime() {
      this.currentTime = new Date().toLocaleString('zh-CN')
    },
    loadStats() {
      this.$axios.get('/yonghu/page', { params: { pageNum: 1, pageSize: 1 } }).then(res => {
        if (res.data.code === 0) this.stats.userCount = res.data.data.total
      })
      this.$axios.get('/yundongxinxi/page', { params: { pageNum: 1, pageSize: 1 } }).then(res => {
        if (res.data.code === 0) this.stats.sportCount = res.data.data.total
      })
      this.$axios.get('/yundongjilu/page', { params: { pageNum: 1, pageSize: 1 } }).then(res => {
        if (res.data.code === 0) this.stats.recordCount = res.data.data.total
      })
      this.$axios.get('/news/page', { params: { pageNum: 1, pageSize: 1 } }).then(res => {
        if (res.data.code === 0) this.stats.newsCount = res.data.data.total
      })
    },
    initCharts() {
      this.userChart = echarts.init(this.$refs.userChart)
      this.userChart.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: ['1月', '2月', '3月', '4月', '5月', '6月'] },
        yAxis: { type: 'value' },
        series: [{
          data: [12, 25, 45, 68, 85, 120],
          type: 'line',
          smooth: true,
          areaStyle: {
            color: {
              type: 'linear',
              x: 0, y: 0, x2: 0, y2: 1,
              colorStops: [
                { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
                { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
              ]
            }
          },
          lineStyle: { color: '#409EFF', width: 3 },
          itemStyle: { color: '#409EFF' }
        }]
      })

      this.sportChart = echarts.init(this.$refs.sportChart)
      this.sportChart.setOption({
        tooltip: { trigger: 'item' },
        series: [{
          type: 'pie',
          radius: ['40%', '70%'],
          data: [
            { value: 35, name: '跑步' },
            { value: 25, name: '游泳' },
            { value: 20, name: '骑行' },
            { value: 15, name: '健身' },
            { value: 5, name: '其他' }
          ],
          emphasis: {
            itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' }
          }
        }]
      })
    }
  }
}
</script>

<style scoped>
.admin-home {
  max-width: 1400px;
  margin: 0 auto;
}

.welcome-card {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  color: #fff;
  padding: 30px;
  border-radius: 12px;
  margin-bottom: 25px;
}

.welcome-card h2 {
  font-size: 24px;
  margin-bottom: 10px;
}

.welcome-card p {
  opacity: 0.9;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 25px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 25px;
  border-radius: 10px;
  color: #fff;
}

.stat-card.blue { background: linear-gradient(135deg, #409EFF, #66b1ff); }
.stat-card.green { background: linear-gradient(135deg, #67C23A, #85ce61); }
.stat-card.orange { background: linear-gradient(135deg, #E6A23C, #ebb563); }
.stat-card.purple { background: linear-gradient(135deg, #9B59B6, #af7ac5); }

.stat-icon {
  font-size: 40px;
  margin-right: 15px;
  opacity: 0.9;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
}

.charts-section {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.chart-box {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.chart-box h4 {
  margin-bottom: 20px;
  color: #333;
}

.chart {
  width: 100%;
  height: 300px;
}
</style>
