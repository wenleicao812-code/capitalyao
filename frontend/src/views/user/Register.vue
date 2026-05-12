<template>
  <div class="register-container">
    <div class="register-left">
      <div class="cube-decoration">
        <div class="cube cube-1"></div>
        <div class="cube cube-2"></div>
        <div class="cube cube-3"></div>
        <div class="cube cube-4"></div>
        <div class="cube cube-5"></div>
        <div class="ring"></div>
      </div>
    </div>
    <div class="register-right">
      <div class="register-card">
        <h2 class="register-title">基于SpringBoot的运动健康管理系统的设计与实现</h2>
        <el-form :model="form" :rules="rules" ref="registerForm" label-width="0">
          <el-form-item prop="yonghuzhanghao">
            <el-input v-model="form.yonghuzhanghao" placeholder="请输入账号" prefix-icon="el-icon-user" size="medium"></el-input>
          </el-form-item>
          <el-form-item prop="mima">
            <el-input v-model="form.mima" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" size="medium" show-password></el-input>
          </el-form-item>
          <el-form-item prop="confirmMima">
            <el-input v-model="form.confirmMima" type="password" placeholder="请确认密码" prefix-icon="el-icon-lock" size="medium" show-password></el-input>
          </el-form-item>
          <el-form-item prop="yonghuxingming">
            <el-input v-model="form.yonghuxingming" placeholder="请输入姓名" prefix-icon="el-icon-user-solid" size="medium"></el-input>
          </el-form-item>
          <el-form-item prop="xingbie">
            <el-select v-model="form.xingbie" placeholder="请选择性别" style="width: 100%" size="medium">
              <el-option label="男" value="男"></el-option>
              <el-option label="女" value="女"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item prop="nianling">
            <el-input v-model.number="form.nianling" placeholder="请输入年龄" prefix-icon="el-icon-date" size="medium"></el-input>
          </el-form-item>
          <el-form-item prop="shoujihao">
            <el-input v-model="form.shoujihao" placeholder="请输入电话" prefix-icon="el-icon-phone" size="medium"></el-input>
          </el-form-item>
          <el-form-item>
            <el-upload
              class="avatar-uploader"
              action="/api/file/upload"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
              :before-upload="beforeAvatarUpload">
              <img v-if="form.touxiang" :src="form.touxiang" class="avatar">
              <i v-else class="el-icon-plus avatar-uploader-icon"></i>
              <div class="avatar-tip">点击上传头像</div>
            </el-upload>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="register-btn" @click="handleRegister" :loading="loading">注册</el-button>
          </el-form-item>
          <el-form-item style="text-align: center;">
            <el-button type="text" @click="goLogin">已有账号，立即登录</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Register',
  data() {
    const validateConfirm = (rule, value, callback) => {
      if (value !== this.form.mima) {
        callback(new Error('两次输入密码不一致'))
      } else {
        callback()
      }
    }
    return {
      loading: false,
      form: {
        yonghuzhanghao: '',
        mima: '',
        confirmMima: '',
        yonghuxingming: '',
        xingbie: '',
        nianling: null,
        shoujihao: '',
        touxiang: ''
      },
      rules: {
        yonghuzhanghao: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        mima: [{ required: true, message: '请输入密码', trigger: 'blur' }, { min: 6, message: '密码至少6位', trigger: 'blur' }],
        confirmMima: [{ required: true, message: '请确认密码', trigger: 'blur' }, { validator: validateConfirm, trigger: 'blur' }],
        yonghuxingming: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        xingbie: [{ required: true, message: '请选择性别', trigger: 'change' }],
        nianling: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
        shoujihao: [{ required: true, message: '请输入电话', trigger: 'blur' }]
      }
    }
  },
  methods: {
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
    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
          this.loading = true
          const data = { ...this.form }
          delete data.confirmMima
          this.$axios.post('/yonghu/register', data).then(res => {
            if (res.data.code === 0) {
              this.$message.success('注册成功')
              this.$router.push('/login')
            } else {
              this.$message.error(res.data.msg)
            }
          }).catch(() => {
            this.$message.error('注册失败')
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    goLogin() {
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.register-container {
  display: flex;
  min-height: 100vh;
  background: linear-gradient(135deg, #e3f2fd 0%, #f0f7ff 50%, #e8f4f8 100%);
  overflow: hidden;
}

.register-left {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.cube-decoration {
  position: relative;
  width: 400px;
  height: 400px;
}

.cube {
  position: absolute;
  border-radius: 12px;
  background: linear-gradient(135deg, rgba(64, 158, 255, 0.3), rgba(64, 158, 255, 0.1));
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.cube-1 { width: 80px; height: 80px; top: 50px; left: 100px; transform: rotate(15deg); animation: float 6s ease-in-out infinite; }
.cube-2 { width: 60px; height: 60px; top: 150px; left: 200px; transform: rotate(-10deg); animation: float 8s ease-in-out infinite 1s; }
.cube-3 { width: 100px; height: 100px; top: 200px; left: 50px; transform: rotate(25deg); animation: float 7s ease-in-out infinite 2s; }
.cube-4 { width: 50px; height: 50px; top: 100px; left: 280px; transform: rotate(-20deg); animation: float 5s ease-in-out infinite 0.5s; }
.cube-5 { width: 70px; height: 70px; top: 280px; left: 180px; transform: rotate(10deg); animation: float 9s ease-in-out infinite 1.5s; }

.ring {
  position: absolute;
  width: 200px;
  height: 200px;
  border: 3px solid rgba(64, 158, 255, 0.2);
  border-radius: 50%;
  top: 100px;
  left: 100px;
  animation: rotate 20s linear infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-20px); }
}

@keyframes rotate {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.register-right {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
}

.register-card {
  width: 420px;
  padding: 40px;
  background: rgba(255, 255, 255, 0.7);
  backdrop-filter: blur(20px);
  border-radius: 20px;
  border: 1px solid rgba(255, 255, 255, 0.5);
  box-shadow: 0 8px 32px rgba(31, 38, 135, 0.1);
}

.register-title {
  text-align: center;
  color: #409EFF;
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 30px;
}

.avatar-uploader {
  text-align: center;
}

.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  line-height: 100px;
  text-align: center;
  border: 1px dashed #ccc;
  border-radius: 8px;
}

.avatar {
  width: 100px;
  height: 100px;
  display: block;
  border-radius: 8px;
  object-fit: cover;
}

.avatar-tip {
  font-size: 12px;
  color: #999;
  margin-top: 8px;
}

.register-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  border-radius: 22px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border: none;
}
</style>
