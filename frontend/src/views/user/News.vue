<template>
  <div class="news-page">
    <div class="news-filter">
      <el-input
        v-model="searchTitle"
        placeholder="搜索资讯标题"
        prefix-icon="el-icon-search"
        style="width: 300px; margin-right: 15px;">
      </el-input>
      <el-select v-model="searchType" placeholder="选择分类" clearable style="width: 150px; margin-right: 15px;">
        <el-option label="运动知识" value="运动知识"></el-option>
        <el-option label="健康饮食" value="健康饮食"></el-option>
        <el-option label="心理健康" value="心理健康"></el-option>
        <el-option label="疾病预防" value="疾病预防"></el-option>
        <el-option label="养生资讯" value="养生资讯"></el-option>
      </el-select>
      <el-button type="primary" @click="loadData">搜索</el-button>
    </div>

    <div class="news-grid">
      <div class="news-card" v-for="item in newsList" :key="item.id" @click="goDetail(item.id)">
        <img :src="item.picture || 'https://picsum.photos/400/250?random=' + item.id" class="news-image">
        <div class="news-content">
          <h4 class="news-title">{{ item.title }}</h4>
          <p class="news-intro">{{ item.introduction }}</p>
          <div class="news-meta">
            <span class="news-type">{{ item.typename }}</span>
            <span class="news-time">{{ formatDate(item.addtime) }}</span>
          </div>
        </div>
      </div>
    </div>

    <el-pagination
      @current-change="handlePageChange"
      :current-page="pageNum"
      :page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next"
      style="margin-top: 30px; text-align: center;">
    </el-pagination>
  </div>
</template>

<script>
export default {
  name: 'News',
  data() {
    return {
      newsList: [],
      pageNum: 1,
      pageSize: 8,
      total: 0,
      searchTitle: '',
      searchType: ''
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.$axios.get('/news/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          title: this.searchTitle,
          typename: this.searchType
        }
      }).then(res => {
        if (res.data.code === 0) {
          this.newsList = res.data.data.records
          this.total = res.data.data.total
        }
      })
    },
    goDetail(id) {
      this.$router.push('/news/' + id)
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleDateString('zh-CN')
    }
  }
}
</script>

<style scoped>
.news-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.news-filter {
  margin-bottom: 25px;
  display: flex;
  align-items: center;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.news-card {
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: all 0.3s;
  background: #fff;
}

.news-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);
}

.news-image {
  width: 100%;
  height: 160px;
  object-fit: cover;
}

.news-content {
  padding: 15px;
}

.news-title {
  font-size: 15px;
  color: #333;
  margin-bottom: 10px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  font-weight: 600;
}

.news-intro {
  font-size: 13px;
  color: #999;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 12px;
  height: 40px;
}

.news-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.news-type {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  color: #fff;
  padding: 3px 10px;
  border-radius: 12px;
  font-size: 12px;
}

.news-time {
  font-size: 12px;
  color: #bbb;
}
</style>
