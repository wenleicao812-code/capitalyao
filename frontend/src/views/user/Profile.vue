<template>
  <div class="profile-page">
    <el-form :model="form" :rules="rules" ref="profileForm" label-width="100px" class="profile-form">
      <div class="form-row">
        <el-form-item label="用户账号" prop="yonghuzhanghao">
          <el-input v-model="form.yonghuzhanghao" disabled></el-input>
        </el-form-item>
        <el-form-item label="用户姓名" prop="yonghuxingming">
          <el-input v-model="form.yonghuxingming"></el-input>
        </el-form-item>
      </div>
      <div class="form-row">
        <el-form-item label="性别" prop="xingbie">
          <el-select v-model="form.xingbie" style="width: 100%">
            <el-option label="男" value="男"></el-option>
            <el-option label="女" value="女"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="年龄" prop="nianling">
          <el-input v-model.number="form.nianling"></el-input>
        </el-form-item>
      </div>
      <div class="form-row">
        <el-form-item label="电话" prop="shoujihao">
          <el-input v-model="form.shoujihao"></el-input>
        </el-form-item>
        <el-form-item label="头像" prop="touxiang">
          <el-upload
            class="avatar-uploader"
            action="/api/file/upload"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            :before-upload="beforeAvatarUpload">
            <img v-if="form.touxiang" :src="form.touxiang" class="avatar">
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
          </el-upload>
          <div class="avatar-tip">点击上传头像</div>
        </el-form-item>
      </div>
      <el-form-item>
        <el-button type="primary" class="submit-btn" @click="handleSubmit">提交</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  name: 'Profile',
  data() {
    return {
      form: {
        id: null,
        yonghuzhanghao: '',
        yonghuxingming: '',
        xingbie: '',
        nianling: null,
        shoujihao: '',
        touxiang: ''
      },
      rules: {
        yonghuxingming: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        xingbie: [{ required: true, message: '请选择性别', trigger: 'change' }],
        nianling: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
        shoujihao: [{ required: true, message: '请输入电话', trigger: 'blur' }]
      }
    }
  },
  mounted() {
    this.loadUserInfo()
  },
  methods: {
    loadUserInfo() {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      if (userInfo.id) {
        this.form = { ...userInfo }
      }
    },
    handleAvatarSuccess(res) {
      if (res.code === 0) {
        this.form.touxiang = res.data.url
        this.$message.success('上传成功')
      }
    },
    beforeAvatarUpload(file) {
      const isJPG = file.type === 'image/jpeg' || file.type === 'image/png'
      const isLt2M = file.size / 1024 / 1024 < 2
      if (!isJPG) {
        this.$message.error('只支持 JPG/PNG 格式')
      }
      if (!isLt2M) {
        this.$message.error('图片大小不能超过 2MB')
      }
      return isJPG && isLt2M
    },
    handleSubmit() {
      this.$refs.profileForm.validate(valid => {
        if (valid) {
          this.$axios.put('/yonghu/update', this.form).then(res => {
            if (res.data.code === 0) {
              this.$message.success('更新成功')
              // 更新本地存储
              const userInfo = { ...this.form }
              delete userInfo.mima
              localStorage.setItem('userInfo', JSON.stringify(userInfo))
            } else {
              this.$message.error(res.data.msg)
            }
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.profile-page {
  max-width: 900px;
  margin: 0 auto;
  background: #fff;
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.avatar-uploader {
  display: inline-block;
}

.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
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

.avatar-tip {
  font-size: 12px;
  color: #999;
  margin-top: 8px;
  text-align: center;
  width: 80px;
}

.submit-btn {
  width: 120px;
  height: 40px;
  border-radius: 20px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border: none;
}
</style>
