<template>
  <div class="home-page">
    <!-- 轮播图 -->
    <el-carousel height="400px" class="banner-carousel">
      <el-carousel-item v-for="(item, index) in banners" :key="index">
        <div class="banner-item" :style="{ backgroundImage: 'url(' + item.image + ')' }">
          <div class="banner-content">
            <h2>{{ item.title }}</h2>
            <p>{{ item.desc }}</p>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>

    <!-- 系统简介 -->
    <div class="section system-intro">
      <h3 class="section-title"><i class="el-icon-info"></i> 系统简介</h3>
      <div class="intro-cards">
        <div class="intro-card">
          <img src="https://picsum.photos/300/200?random=10" alt="">
          <p>科学的运动管理方案，帮助您制定合理的运动计划</p>
        </div>
        <div class="intro-card">
          <img src="https://picsum.photos/300/200?random=11" alt="">
          <p>全面的健康数据追踪，实时掌握身体状况</p>
        </div>
        <div class="intro-card">
          <img src="https://picsum.photos/300/200?random=12" alt="">
          <p>专业的饮食建议，营养均衡每一天</p>
        </div>
      </div>
    </div>

    <!-- 数据卡片 -->
    <div class="section data-cards">
      <h3 class="section-title"><i class="el-icon-data-line"></i> 健康数据概览</h3>
      <div class="cards-row">
        <div class="data-card blue">
          <div class="card-icon"><i class="el-icon-s-flag"></i></div>
          <div class="card-info">
            <div class="card-value">{{ stats.yundongCount }}</div>
            <div class="card-label">运动记录</div>
          </div>
        </div>
        <div class="data-card green">
          <div class="card-icon"><i class="el-icon-first-aid-kit"></i></div>
          <div class="card-info">
            <div class="card-value">{{ stats.shentiCount }}</div>
            <div class="card-label">身体数据</div>
          </div>
        </div>
        <div class="data-card orange">
          <div class="card-icon"><i class="el-icon-food"></i></div>
          <div class="card-info">
            <div class="card-value">{{ stats.yinshiCount }}</div>
            <div class="card-label">饮食计划</div>
          </div>
        </div>
        <div class="data-card purple">
          <div class="card-icon"><i class="el-icon-s-management"></i></div>
          <div class="card-info">
            <div class="card-value">{{ stats.mubiaoCount }}</div>
            <div class="card-label">运动目标</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="section charts-section">
      <h3 class="section-title"><i class="el-icon-s-data"></i> 数据可视化</h3>
      <div class="charts-row">
        <div class="chart-box">
          <div ref="yundongChart" class="chart"></div>
        </div>
        <div class="chart-box">
          <div ref="shentiChart" class="chart"></div>
        </div>
      </div>
    </div>

    <!-- 健康资讯 -->
    <div class="section news-section">
      <h3 class="section-title"><i class="el-icon-document"></i> 健康资讯</h3>
      <div class="news-list">
        <div class="news-item" v-for="item in newsList" :key="item.id" @click="goNewsDetail(item.id)">
          <img :src="item.picture" class="news-img">
          <div class="news-info">
            <h4>{{ item.title }}</h4>
            <p>{{ item.introduction }}</p>
            <span class="news-time">{{ formatDate(item.addtime) }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'Home',
  data() {
    return {
      banners: [
        { title: '科学运动 健康生活', desc: '制定个性化运动计划，让健康触手可及', image: 'https://picsum.photos/1200/400?random=1' },
        { title: '数据驱动 精准管理', desc: '全面追踪身体数据，实时掌握健康状态', image: 'https://picsum.photos/1200/400?random=2' },
        { title: '均衡饮食 营养搭配', desc: '专业饮食建议，让每一餐都营养均衡', image: 'https://picsum.photos/1200/400?random=3' }
      ],
      stats: {
        yundongCount: 0,
        shentiCount: 0,
        yinshiCount: 0,
        mubiaoCount: 0
      },
      newsList: [],
      yundongChart: null,
      shentiChart: null
    }
  },
  mounted() {
    this.loadData()
    this.$nextTick(() => {
      this.initCharts()
    })
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
    if (this.yundongChart) this.yundongChart.dispose()
    if (this.shentiChart) this.shentiChart.dispose()
  },
  methods: {
    loadData() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      const yonghuzhanghao = userInfo.yonghuzhanghao

      // 获取统计数据
      this.$axios.get('/yundongjilu/list', { params: { yonghuzhanghao } }).then(res => {
        if (res.data.code === 0) {
          this.stats.yundongCount = res.data.data.length
        }
      })
      this.$axios.get('/shentishuju/list', { params: { yonghuzhanghao } }).then(res => {
        if (res.data.code === 0) {
          this.stats.shentiCount = res.data.data.length
        }
      })
      this.$axios.get('/yinshijihua/list', { params: { yonghuzhanghao } }).then(res => {
        if (res.data.code === 0) {
          this.stats.yinshiCount = res.data.data.length
        }
      })
      this.$axios.get('/yundongmubiao/list', { params: { yonghuzhanghao } }).then(res => {
        if (res.data.code === 0) {
          this.stats.mubiaoCount = res.data.data.length
        }
      })

      // 获取资讯
      this.$axios.get('/news/list').then(res => {
        if (res.data.code === 0) {
          this.newsList = res.data.data.slice(0, 4)
        }
      })
    },
    initCharts() {
      // 运动记录统计图
      this.yundongChart = echarts.init(this.$refs.yundongChart)
      this.yundongChart.setOption({
        title: { text: '运动类型分布', left: 'center', textStyle: { fontSize: 16 } },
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

      // 身体数据趋势图
      this.shentiChart = echarts.init(this.$refs.shentiChart)
      this.shentiChart.setOption({
        title: { text: '体重变化趋势', left: 'center', textStyle: { fontSize: 16 } },
        tooltip: { trigger: 'axis' },
        xAxis: {
          type: 'category',
          data: ['1月', '2月', '3月', '4月', '5月', '6月']
        },
        yAxis: { type: 'value', name: '体重(kg)' },
        series: [{
          data: [70, 69, 68, 67, 66, 65],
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
    },
    handleResize() {
      if (this.yundongChart) this.yundongChart.resize()
      if (this.shentiChart) this.shentiChart.resize()
    },
    goNewsDetail(id) {
      this.$router.push('/news/' + id)
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleDateString('zh-CN')
    }
  }
}
</script>

<style scoped>
.home-page {
  max-width: 1400px;
  margin: 0 auto;
}

.banner-carousel {
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 30px;
}

.banner-item {
  height: 100%;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.banner-item::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.3);
}

.banner-content {
  position: relative;
  text-align: center;
  color: #fff;
}

.banner-content h2 {
  font-size: 36px;
  margin-bottom: 15px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.3);
}

.banner-content p {
  font-size: 18px;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.3);
}

.section {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.section-title {
  font-size: 18px;
  color: #333;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

.section-title i {
  margin-right: 10px;
  color: #409EFF;
  font-size: 20px;
}

.intro-cards {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.intro-card {
  text-align: center;
}

.intro-card img {
  width: 100%;
  height: 180px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 12px;
}

.intro-card p {
  color: #666;
  font-size: 14px;
  line-height: 1.6;
}

.cards-row {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.data-card {
  display: flex;
  align-items: center;
  padding: 20px;
  border-radius: 10px;
  color: #fff;
}

.data-card.blue { background: linear-gradient(135deg, #409EFF, #66b1ff); }
.data-card.green { background: linear-gradient(135deg, #67C23A, #85ce61); }
.data-card.orange { background: linear-gradient(135deg, #E6A23C, #ebb563); }
.data-card.purple { background: linear-gradient(135deg, #9B59B6, #af7ac5); }

.card-icon {
  font-size: 36px;
  margin-right: 15px;
  opacity: 0.9;
}

.card-value {
  font-size: 28px;
  font-weight: bold;
  margin-bottom: 5px;
}

.card-label {
  font-size: 14px;
  opacity: 0.9;
}

.charts-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.chart-box {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.chart {
  width: 100%;
  height: 300px;
}

.news-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.news-item {
  display: flex;
  cursor: pointer;
  padding: 15px;
  border-radius: 8px;
  transition: all 0.3s;
  border: 1px solid #eee;
}

.news-item:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.news-img {
  width: 120px;
  height: 90px;
  object-fit: cover;
  border-radius: 6px;
  margin-right: 15px;
}

.news-info {
  flex: 1;
  overflow: hidden;
}

.news-info h4 {
  font-size: 15px;
  color: #333;
  margin-bottom: 8px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.news-info p {
  font-size: 13px;
  color: #999;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 8px;
}

.news-time {
  font-size: 12px;
  color: #bbb;
}
</style>
