<template>
  <div class="forum-page">
    <div class="forum-header">
      <h3><i class="el-icon-chat-dot-square"></i> 论坛交流</h3>
      <el-button type="primary" icon="el-icon-edit" @click="showPostDialog = true">发布帖子</el-button>
    </div>

    <div class="post-list">
      <div class="post-item" v-for="item in postList" :key="item.id">
        <div class="post-avatar">
          <img :src="item.avatarurl || 'https://picsum.photos/50/50?random=' + item.id" alt="">
        </div>
        <div class="post-content">
          <h4 class="post-title" @click="goDetail(item.id)">{{ item.title }}</h4>
          <p class="post-summary">{{ item.content }}</p>
          <div class="post-meta">
            <span class="post-author"><i class="el-icon-user"></i> {{ item.username }}</span>
            <span class="post-time"><i class="el-icon-time"></i> {{ formatDate(item.addtime) }}</span>
            <span class="post-reply"><i class="el-icon-chat-line-round"></i> {{ item.replyCount || 0 }} 回复</span>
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

    <!-- 发布帖子对话框 -->
    <el-dialog title="发布帖子" :visible.sync="showPostDialog" width="600px">
      <el-form :model="postForm" :rules="postRules" ref="postForm" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="postForm.title" placeholder="请输入帖子标题"></el-input>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input type="textarea" v-model="postForm.content" rows="6" placeholder="请输入帖子内容"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="showPostDialog = false">取消</el-button>
        <el-button type="primary" @click="submitPost">发布</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Forum',
  data() {
    return {
      postList: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      showPostDialog: false,
      postForm: {
        title: '',
        content: ''
      },
      postRules: {
        title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
        content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.$axios.get('/forum/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize
        }
      }).then(res => {
        if (res.data.code === 0) {
          this.postList = res.data.data.records
          this.total = res.data.data.total
        }
      })
    },
    submitPost() {
      this.$refs.postForm.validate(valid => {
        if (valid) {
          const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
          const data = {
            ...this.postForm,
            userid: userInfo.id,
            username: userInfo.yonghuxingming || userInfo.yonghuzhanghao,
            avatarurl: userInfo.touxiang
          }
          this.$axios.post('/forum', data).then(res => {
            if (res.data.code === 0) {
              this.$message.success('发布成功')
              this.showPostDialog = false
              this.postForm = { title: '', content: '' }
              this.loadData()
            }
          })
        }
      })
    },
    goDetail(id) {
      this.$message.info('帖子详情功能开发中...')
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
.forum-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.forum-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
}

.forum-header h3 {
  font-size: 20px;
  color: #333;
}

.forum-header h3 i {
  color: #409EFF;
  margin-right: 8px;
}

.post-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.post-item {
  display: flex;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 10px;
  transition: all 0.3s;
}

.post-item:hover {
  background: #f0f7ff;
  transform: translateX(5px);
}

.post-avatar {
  margin-right: 15px;
  flex-shrink: 0;
}

.post-avatar img {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  object-fit: cover;
}

.post-content {
  flex: 1;
  overflow: hidden;
}

.post-title {
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
  cursor: pointer;
  font-weight: 600;
}

.post-title:hover {
  color: #409EFF;
}

.post-summary {
  font-size: 13px;
  color: #999;
  line-height: 1.5;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.post-meta {
  display: flex;
  gap: 20px;
  font-size: 12px;
  color: #bbb;
}

.post-meta i {
  margin-right: 4px;
}
</style>
