<template>
  <div class="news-detail-page">
    <div class="news-header">
      <h1>{{ news.title }}</h1>
      <div class="news-meta">
        <span class="news-type">{{ news.typename }}</span>
        <span class="news-author"><i class="el-icon-user"></i> {{ news.name }}</span>
        <span class="news-time"><i class="el-icon-time"></i> {{ formatDate(news.addtime) }}</span>
        <span class="news-views"><i class="el-icon-view"></i> {{ news.clicknum }} 次阅读</span>
      </div>
    </div>
    <div class="news-cover" v-if="news.picture">
      <img :src="news.picture" alt="">
    </div>
    <div class="news-body" v-html="news.content"></div>
    <div class="news-actions">
      <el-button :type="isLiked ? 'primary' : 'default'" icon="el-icon-thumb" @click="handleLike">
        点赞 ({{ news.thumbsupnum }})
      </el-button>
      <el-button :type="isCollected ? 'primary' : 'default'" icon="el-icon-star-off" @click="handleCollect">
        收藏 ({{ news.storeupnum }})
      </el-button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'NewsDetail',
  data() {
    return {
      news: {},
      isLiked: false,
      isCollected: false
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      const id = this.$route.params.id
      this.$axios.get('/news/' + id).then(res => {
        if (res.data.code === 0) {
          this.news = res.data.data
        }
      })
    },
    handleLike() {
      this.isLiked = !this.isLiked
      this.news.thumbsupnum += this.isLiked ? 1 : -1
      this.$message.success(this.isLiked ? '点赞成功' : '取消点赞')
    },
    handleCollect() {
      this.isCollected = !this.isCollected
      this.news.storeupnum += this.isCollected ? 1 : -1
      this.$message.success(this.isCollected ? '收藏成功' : '取消收藏')
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleDateString('zh-CN')
    }
  }
}
</script>

<style scoped>
.news-detail-page {
  max-width: 900px;
  margin: 0 auto;
  background: #fff;
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.news-header {
  text-align: center;
  margin-bottom: 30px;
}

.news-header h1 {
  font-size: 28px;
  color: #333;
  margin-bottom: 20px;
  line-height: 1.4;
}

.news-meta {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 20px;
  color: #999;
  font-size: 14px;
}

.news-type {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  color: #fff;
  padding: 4px 12px;
  border-radius: 15px;
  font-size: 13px;
}

.news-cover {
  margin-bottom: 30px;
  border-radius: 10px;
  overflow: hidden;
}

.news-cover img {
  width: 100%;
  max-height: 400px;
  object-fit: cover;
}

.news-body {
  font-size: 16px;
  line-height: 1.8;
  color: #333;
}

.news-body p {
  margin-bottom: 15px;
}

.news-actions {
  margin-top: 40px;
  padding-top: 30px;
  border-top: 1px solid #eee;
  text-align: center;
}

.news-actions .el-button {
  margin: 0 15px;
  padding: 12px 30px;
}
</style>
