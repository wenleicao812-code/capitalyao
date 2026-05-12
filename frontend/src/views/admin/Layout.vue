<template>
  <div class="admin-layout">
    <!-- 顶部导航栏 -->
    <div class="top-nav">
      <div class="nav-item" :class="{ active: $route.path === '/admin/home' }" @click="$router.push('/admin/home')">
        <i class="el-icon-s-home"></i> 系统首页
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/profile' }" @click="$router.push('/admin/profile')">
        <i class="el-icon-user"></i> 个人中心
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/users' }" @click="$router.push('/admin/users')">
        <i class="el-icon-s-custom"></i> 用户
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/yundongxinxi' }" @click="$router.push('/admin/yundongxinxi')">
        <i class="el-icon-s-flag"></i> 运动目标
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/yundongjilu' }" @click="$router.push('/admin/yundongjilu')">
        <i class="el-icon-s-order"></i> 运动记录
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/shentishuju' }" @click="$router.push('/admin/shentishuju')">
        <i class="el-icon-first-aid-kit"></i> 健康信息
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/yundongmubiao' }" @click="$router.push('/admin/yundongmubiao')">
        <i class="el-icon-s-management"></i> 运动计划
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/yinshijihua' }" @click="$router.push('/admin/yinshijihua')">
        <i class="el-icon-food"></i> 饮食计划
      </div>
      <div class="nav-item" :class="{ active: $route.path === '/admin/announcement' }" @click="$router.push('/admin/announcement')">
        <i class="el-icon-s-tools"></i> 系统管理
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
  name: 'AdminLayout',
  computed: {
    breadcrumbTitle() {
      const titles = {
        '/admin/home': '系统首页',
        '/admin/profile': '个人信息',
        '/admin/users': '用户管理',
        '/admin/yundongxinxi': '运动项目管理',
        '/admin/yundongjilu': '运动记录管理',
        '/admin/shentishuju': '健康信息管理',
        '/admin/yundongmubiao': '运动计划管理',
        '/admin/yinshijihua': '饮食计划管理',
        '/admin/announcement': '系统公告'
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
        this.$router.push('/admin/login')
      })
    }
  }
}
</script>

<style scoped>
.admin-layout {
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
  padding: 0 18px;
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
