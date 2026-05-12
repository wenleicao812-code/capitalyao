<template>
  <div class="admin-login-container">
    <div class="login-left">
      <div class="cube-decoration">
        <div class="cube cube-1"></div>
        <div class="cube cube-2"></div>
        <div class="cube cube-3"></div>
        <div class="cube cube-4"></div>
        <div class="cube cube-5"></div>
        <div class="ring"></div>
      </div>
    </div>
    <div class="login-right">
      <div class="login-card">
        <h2 class="login-title">基于SpringBoot的运动健康管理系统的设计与实现登录</h2>
        <el-form :model="form" :rules="rules" ref="loginForm" label-width="0">
          <el-form-item prop="username">
            <el-input v-model="form.username" placeholder="请输入账号" prefix-icon="el-icon-user" size="medium"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input v-model="form.password" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" size="medium" show-password></el-input>
          </el-form-item>
          <el-form-item prop="role">
            <el-select v-model="form.role" placeholder="请选择角色" style="width: 100%" size="medium">
              <el-option label="管理员" value="管理员"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <div class="login-links">
              <el-button type="text" class="register-link" @click="goRegister">注册用户</el-button>
              <el-button type="text" class="user-link" @click="$router.push('/login')">普通用户登录？</el-button>
            </div>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="login-btn" @click="handleLogin" :loading="loading">登录</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AdminLogin',
  data() {
    return {
      loading: false,
      form: {
        username: 'admin',
        password: '123456',
        role: '管理员'
      },
      rules: {
        username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        role: [{ required: true, message: '请选择角色', trigger: 'change' }]
      }
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          const loginData = { username: this.form.username, password: this.form.password }
          this.$axios.post('/users/login', loginData).then(res => {
            if (res.data.code === 0) {
              this.$store.dispatch('login', {
                token: res.data.data.token,
                user: res.data.data.user,
                role: '管理员'
              })
              this.$message.success('登录成功')
              this.$router.push('/admin')
            } else {
              this.$message.error(res.data.msg)
            }
          }).catch(() => {
            this.$message.error('登录失败')
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    goRegister() {
      this.$router.push('/register')
    }
  }
}
</script>

<style scoped>
.admin-login-container {
  display: flex;
  min-height: 100vh;
  background: linear-gradient(135deg, #e3f2fd 0%, #f0f7ff 50%, #e8f4f8 100%);
  overflow: hidden;
}

.login-left {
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

.login-right {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
}

.login-card {
  width: 420px;
  padding: 50px 40px;
  background: rgba(255, 255, 255, 0.7);
  backdrop-filter: blur(20px);
  border-radius: 20px;
  border: 1px solid rgba(255, 255, 255, 0.5);
  box-shadow: 0 8px 32px rgba(31, 38, 135, 0.1);
}

.login-title {
  text-align: center;
  color: #409EFF;
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 40px;
}

.register-link {
  color: #409EFF;
  font-size: 14px;
}

.login-links {
  display: flex;
  justify-content: space-between;
  width: 100%;
}

.user-link {
  color: #909399;
  font-size: 14px;
}

.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  border-radius: 22px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border: none;
}
</style>
