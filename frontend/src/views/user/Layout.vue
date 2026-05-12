<template>
  <div class="user-layout">
    <!-- 顶部导航栏 -->
    <div class="top-nav">
      <div class="nav-item" :class="{ active: $route.path === '/home' }" @click="$router.push('/home')">
        <i class="el-icon-s-home"></i> 系统首页
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/profile' }" @click="$router.push('/profile')">
        <i class="el-icon-user"></i> 个人中心
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/yundongmubiao' }" @click="$router.push('/yundongmubiao')">
        <i class="el-icon-s-flag"></i> 运动目标
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/yundongjilu' }" @click="$router.push('/yundongjilu')">
        <i class="el-icon-s-order"></i> 运动记录
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/shentishuju' }" @click="$router.push('/shentishuju')">
        <i class="el-icon-first-aid-kit"></i> 健康信息
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/yundongjihua' }" @click="$router.push('/yundongjihua')">
        <i class="el-icon-s-management"></i> 运动计划
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/yinshijihua' }" @click="$router.push('/yinshijihua')">
        <i class="el-icon-food"></i> 饮食计划
      </div>
      <div class="nav-item logout" @click="handleLogout">
        <i class="el-icon-switch-button"></i> 退出
      </div>
    </div>

    <!-- 面包屑 -->
    <div class="breadcrumb">
      <span>首页</span>
      <span v-if="breadcrumbTitle"> | {{ breadcrumbTitle }}</span>
    </div>

    <!-- 内容区域 -->
    <div class="content-area">
      <router-view />
    </div>
  </div>
</template>

<script>
export default {
  name: 'UserLayout',
  computed: {
    breadcrumbTitle() {
      const titles = {
        '/home': '',
        '/profile': '个人信息',
        '/yundongmubiao': '运动目标',
        '/yundongjilu': '运动记录',
        '/shentishuju': '健康信息',
        '/yundongjihua': '运动计划',
        '/yinshijihua': '饮食计划',
        '/news': '健康资讯',
        '/forum': '论坛交流'
      }
      return titles[this.$route.path] || ''
    }
  },
  methods: {
    handleLogout() {
      this.$confirm('确认退出登录?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$store.dispatch('logout')
        this.$message.success('已退出')
        this.$router.push('/login')
      })
    }
  }
}
</script>

<style scoped>
.user-layout {
  min-height: 100vh;
  background: #f0f5ff;
}

.top-nav {
  display: flex;
  align-items: center;
  background: #fff;
  padding: 0 30px;
  height: 56px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  position: sticky;
  top: 0;
  z-index: 100;
}

.nav-item {
  padding: 0 20px;
  height: 56px;
  line-height: 56px;
  cursor: pointer;
  color: #666;
  font-size: 14px;
  transition: all 0.3s;
  border-bottom: 3px solid transparent;
}

.nav-item:hover {
  color: #409EFF;
}

.nav-item.active {
  color: #fff;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  border-radius: 4px 4px 0 0;
  border-bottom-color: #409EFF;
}

.nav-item i {
  margin-right: 6px;
}

.nav-item.logout {
  margin-left: auto;
  color: #f56c6c;
}

.nav-item.logout:hover {
  color: #f78989;
}

.breadcrumb {
  padding: 15px 30px;
  background: #fff;
  border-bottom: 1px solid #e8e8e8;
  font-size: 14px;
  color: #666;
}

.breadcrumb span:first-child {
  color: #409EFF;
  cursor: pointer;
}

.content-area {
  padding: 20px 30px;
}
</style>
