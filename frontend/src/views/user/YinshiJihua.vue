<template>
  <div class="yinshijihua-page">
    <div class="section-title">
      <h3><i class="el-icon-food"></i> 饮食计划推荐</h3>
      <p>基于您的身体数据和饮食偏好，为您推荐最健康的饮食方案</p>
    </div>

    <div class="diet-cards">
      <div class="diet-card" v-for="(item, index) in recommendList" :key="index">
        <div class="diet-header">
          <div class="diet-icon">
            <i :class="getDietIcon(index)"></i>
          </div>
          <div class="diet-calories">{{ item.calories }}</div>
        </div>
        <h4 class="diet-name">{{ item.name }}</h4>
        <p class="diet-desc">{{ item.description }}</p>
        <div class="meal-list">
          <div class="meal-item">
            <span class="meal-label">早餐</span>
            <span class="meal-content">{{ item.breakfast }}</span>
          </div>
          <div class="meal-item">
            <span class="meal-label">午餐</span>
            <span class="meal-content">{{ item.lunch }}</span>
          </div>
          <div class="meal-item">
            <span class="meal-label">晚餐</span>
            <span class="meal-content">{{ item.dinner }}</span>
          </div>
        </div>
        <div class="diet-actions">
          <el-button type="primary" size="small" @click="addToPlan(item)">采用此方案</el-button>
          <el-button size="small" icon="el-icon-star-off" @click="collect(item)">收藏</el-button>
        </div>
      </div>
    </div>

    <!-- 我的饮食计划 -->
    <div class="my-diet-section" v-if="myPlans.length > 0">
      <h3><i class="el-icon-s-order"></i> 我的饮食计划</h3>
      <el-table :data="myPlans" border style="width: 100%">
        <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
        <el-table-column prop="yinshijihua" label="饮食计划" min-width="200"></el-table-column>
        <el-table-column prop="fabushijian" label="发布时间" min-width="160">
          <template slot-scope="scope">
            {{ formatDate(scope.row.fabushijian) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" style="color: #f56c6c" @click="removePlan(scope.row)">移除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
export default {
  name: 'YinshiJihua',
  data() {
    return {
      recommendList: [],
      myPlans: []
    }
  },
  mounted() {
    this.loadRecommend()
    this.loadMyPlans()
  },
  methods: {
    loadRecommend() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.$axios.get('/recommend/yinshi', {
        params: { yonghuzhanghao: userInfo.yonghuzhanghao }
      }).then(res => {
        if (res.data.code === 0) {
          this.recommendList = res.data.data
        }
      })
    },
    loadMyPlans() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.$axios.get('/yinshijihua/list', {
        params: { yonghuzhanghao: userInfo.yonghuzhanghao }
      }).then(res => {
        if (res.data.code === 0) {
          this.myPlans = res.data.data
        }
      })
    },
    getDietIcon(index) {
      const icons = ['el-icon-food', 'el-icon-dish', 'el-icon-dinner']
      return icons[index % 3]
    },
    addToPlan(item) {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      const data = {
        yinshijihua: item.name,
        yonghuzhanghao: userInfo.yonghuzhanghao,
        yonghuxingming: userInfo.yonghuxingming,
        fabushijian: new Date()
      }
      this.$axios.post('/yinshijihua', data).then(res => {
        if (res.data.code === 0) {
          this.$message.success('已采用此饮食方案')
          this.loadMyPlans()
        }
      })
    },
    collect(item) {
      this.$message.success('收藏成功')
    },
    removePlan(row) {
      this.$confirm('确认移除该饮食计划?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/yinshijihua/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('移除成功')
            this.loadMyPlans()
          }
        })
      })
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleString('zh-CN')
    }
  }
}
</script>

<style scoped>
.yinshijihua-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.section-title {
  text-align: center;
  margin-bottom: 30px;
}

.section-title h3 {
  font-size: 22px;
  color: #333;
  margin-bottom: 10px;
}

.section-title h3 i {
  color: #67C23A;
  margin-right: 8px;
}

.section-title p {
  color: #999;
  font-size: 14px;
}

.diet-cards {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 40px;
}

.diet-card {
  background: linear-gradient(135deg, #f0f9eb, #ffffff);
  border-radius: 12px;
  padding: 25px;
  border: 1px solid #e1f3d8;
  transition: all 0.3s;
}

.diet-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(103, 194, 58, 0.15);
  border-color: #67C23A;
}

.diet-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.diet-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #67C23A, #85ce61);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}

.diet-calories {
  background: linear-gradient(135deg, #E6A23C, #ebb563);
  color: #fff;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
}

.diet-name {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
  font-weight: 600;
}

.diet-desc {
  font-size: 13px;
  color: #999;
  margin-bottom: 15px;
  line-height: 1.5;
}

.meal-list {
  margin-bottom: 20px;
}

.meal-item {
  display: flex;
  margin-bottom: 10px;
  font-size: 13px;
}

.meal-label {
  width: 50px;
  color: #67C23A;
  font-weight: 600;
  flex-shrink: 0;
}

.meal-content {
  color: #666;
  flex: 1;
}

.diet-actions {
  display: flex;
  gap: 10px;
}

.my-diet-section {
  margin-top: 40px;
  padding-top: 30px;
  border-top: 1px solid #eee;
}

.my-diet-section h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 20px;
}

.my-diet-section h3 i {
  color: #67C23A;
  margin-right: 8px;
}
</style>
