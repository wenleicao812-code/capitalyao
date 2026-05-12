<template>
  <div class="admin-profile-page">
    <el-form :model="form" ref="profileForm" label-width="100px" class="profile-form">
      <el-form-item label="用户名">
        <el-input v-model="form.username" disabled></el-input>
      </el-form-item>
      <el-form-item label="头像">
        <el-upload
          class="avatar-uploader"
          action="/api/file/upload"
          :show-file-list="false"
          :on-success="handleAvatarSuccess">
          <img v-if="form.avatar" :src="form.avatar" class="avatar">
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
        </el-upload>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" class="submit-btn" @click="handleSubmit">提交</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  name: 'AdminProfile',
  data() {
    return {
      form: {
        id: null,
        username: '',
        avatar: ''
      }
    }
  },
  mounted() {
    this.loadInfo()
  },
  methods: {
    loadInfo() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.form.id = userInfo.id
      this.form.username = userInfo.username
    },
    handleAvatarSuccess(res) {
      if (res.code === 0) {
        this.form.avatar = res.data.url
        this.$message.success('上传成功')
      }
    },
    handleSubmit() {
      this.$axios.put('/users/update', this.form).then(res => {
        if (res.data.code === 0) {
          this.$message.success('更新成功')
        }
      })
    }
  }
}
</script>

<style scoped>
.admin-profile-page {
  max-width: 600px;
  margin: 0 auto;
  background: #fff;
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.avatar-uploader {
  display: inline-block;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 80px;
  height: 80px;
  line-height: 80px;
  text-align: center;
  border: 1px dashed #ccc;
  border-radius: 8px;
}

.avatar {
  width: 80px;
  height: 80px;
  display: block;
  border-radius: 8px;
  object-fit: cover;
}

.submit-btn {
  width: 120px;
  height: 40px;
  border-radius: 20px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border: none;
}
</style>
