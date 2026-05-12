<template>
  <div class="yundongjihua-page">
    <div class="section-title">
      <h3><i class="el-icon-s-management"></i> 运动计划推荐</h3>
      <p>基于您的身体数据和运动偏好，为您推荐最适合的运动方案</p>
    </div>

    <div class="recommend-cards">
      <div class="recommend-card" v-for="(item, index) in recommendList" :key="index">
        <div class="card-header">
          <div class="card-icon">
            <i :class="getSportIcon(item.yundongleixing)"></i>
          </div>
          <div class="card-tag">推荐 {{ index + 1 }}</div>
        </div>
        <h4 class="card-title">{{ item.yundongxiangmu }}</h4>
        <div class="card-info">
          <p><i class="el-icon-s-flag"></i> 类型：{{ item.yundongleixing }}</p>
          <p><i class="el-icon-user"></i> 适合人群：{{ item.shiherenqun }}</p>
          <p><i class="el-icon-fire"></i> 消耗热量：{{ item.xiaohaoreliang }}</p>
          <p><i class="el-icon-time"></i> 建议时长：{{ item.jianyishizhang }}</p>
        </div>
        <div class="card-actions">
          <el-button type="primary" size="small" @click="addToPlan(item)">加入计划</el-button>
          <el-button size="small" icon="el-icon-star-off" @click="collect(item)">收藏</el-button>
        </div>
      </div>
    </div>

    <!-- 我的运动计划 -->
    <div class="my-plan-section" v-if="myPlans.length > 0">
      <h3><i class="el-icon-s-order"></i> 我的运动计划</h3>
      <el-table :data="myPlans" border style="width: 100%">
        <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
        <el-table-column prop="yundongmingcheng" label="运动名称" min-width="120"></el-table-column>
        <el-table-column prop="yundongleixing" label="运动类型" min-width="120"></el-table-column>
        <el-table-column prop="mubiao" label="目标" min-width="200"></el-table-column>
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
  name: 'YundongJihua',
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
      this.$axios.get('/recommend/yundong', {
        params: { yonghuzhanghao: userInfo.yonghuzhanghao }
      }).then(res => {
        if (res.data.code === 0) {
          this.recommendList = res.data.data
        }
      })
    },
    loadMyPlans() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.$axios.get('/yundongmubiao/list', {
        params: { yonghuzhanghao: userInfo.yonghuzhanghao }
      }).then(res => {
        if (res.data.code === 0) {
          this.myPlans = res.data.data
        }
      })
    },
    getSportIcon(type) {
      const icons = {
        '跑步': 'el-icon-s-promotion',
        '游泳': 'el-icon-water-cup',
        '骑行': 'el-icon-bicycle',
        '瑜伽': 'el-icon-meditation',
        '健身': 'el-icon-s-goods',
        '球类运动': 'el-icon-basketball',
        '攀岩': 'el-icon-mountain',
        '徒步': 'el-icon-map-location'
      }
      return icons[type] || 'el-icon-s-flag'
    },
    addToPlan(item) {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      const data = {
        yundongmingcheng: item.yundongxiangmu,
        yundongleixing: item.yundongleixing,
        mubiao: item.jianyishizhang + '，' + item.xiaohaoreliang,
        yonghuzhanghao: userInfo.yonghuzhanghao,
        yonghuxingming: userInfo.yonghuxingming
      }
      this.$axios.post('/yundongmubiao', data).then(res => {
        if (res.data.code === 0) {
          this.$message.success('已加入运动计划')
          this.loadMyPlans()
        }
      })
    },
    collect(item) {
      this.$message.success('收藏成功')
    },
    removePlan(row) {
      this.$confirm('确认移除该运动计划?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/yundongmubiao/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('移除成功')
            this.loadMyPlans()
          }
        })
      })
    }
  }
}
</script>

<style scoped>
.yundongjihua-page {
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
  color: #409EFF;
  margin-right: 8px;
}

.section-title p {
  color: #999;
  font-size: 14px;
}

.recommend-cards {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 40px;
}

.recommend-card {
  background: linear-gradient(135deg, #f5f7fa, #ffffff);
  border-radius: 12px;
  padding: 25px;
  border: 1px solid #e8e8e8;
  transition: all 0.3s;
  position: relative;
  overflow: hidden;
}

.recommend-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(64, 158, 255, 0.15);
  border-color: #409EFF;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.card-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}

.card-tag {
  background: linear-gradient(135deg, #f56c6c, #f78989);
  color: #fff;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
}

.card-title {
  font-size: 18px;
  color: #333;
  margin-bottom: 15px;
  font-weight: 600;
}

.card-info p {
  font-size: 13px;
  color: #666;
  margin-bottom: 8px;
  display: flex;
  align-items: center;
}

.card-info p i {
  margin-right: 8px;
  color: #409EFF;
  width: 16px;
}

.card-actions {
  margin-top: 20px;
  display: flex;
  gap: 10px;
}

.my-plan-section {
  margin-top: 40px;
  padding-top: 30px;
  border-top: 1px solid #eee;
}

.my-plan-section h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 20px;
}

.my-plan-section h3 i {
  color: #409EFF;
  margin-right: 8px;
}
</style>
