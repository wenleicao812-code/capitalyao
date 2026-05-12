import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  // 用户端
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/user/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/user/Register.vue')
  },
  {
    path: '/',
    component: () => import('@/views/user/Layout.vue'),
    redirect: '/home',
    children: [
      { path: 'home', name: 'Home', component: () => import('@/views/user/Home.vue') },
      { path: 'profile', name: 'Profile', component: () => import('@/views/user/Profile.vue') },
      { path: 'yundongmubiao', name: 'YundongMubiao', component: () => import('@/views/user/YundongMubiao.vue') },
      { path: 'yundongjilu', name: 'YundongJilu', component: () => import('@/views/user/YundongJilu.vue') },
      { path: 'shentishuju', name: 'ShentiShuju', component: () => import('@/views/user/ShentiShuju.vue') },
      { path: 'news', name: 'News', component: () => import('@/views/user/News.vue') },
      { path: 'news/:id', name: 'NewsDetail', component: () => import('@/views/user/NewsDetail.vue') },
      { path: 'yundongjihua', name: 'YundongJihua', component: () => import('@/views/user/YundongJihua.vue') },
      { path: 'yinshijihua', name: 'YinshiJihua', component: () => import('@/views/user/YinshiJihua.vue') },
      { path: 'forum', name: 'Forum', component: () => import('@/views/user/Forum.vue') }
    ]
  },
  // 管理端
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/Login.vue')
  },
  {
    path: '/admin',
    component: () => import('@/views/admin/Layout.vue'),
    redirect: '/admin/home',
    children: [
      { path: 'home', name: 'AdminHome', component: () => import('@/views/admin/Home.vue') },
      { path: 'profile', name: 'AdminProfile', component: () => import('@/views/admin/Profile.vue') },
      { path: 'users', name: 'AdminUsers', component: () => import('@/views/admin/Users.vue') },
      { path: 'yundongxinxi', name: 'AdminYundongxinxi', component: () => import('@/views/admin/Yundongxinxi.vue') },
      { path: 'yundongjilu', name: 'AdminYundongjilu', component: () => import('@/views/admin/Yundongjilu.vue') },
      { path: 'yundongmubiao', name: 'AdminYundongmubiao', component: () => import('@/views/admin/Yundongmubiao.vue') },
      { path: 'shentishuju', name: 'AdminShentishuju', component: () => import('@/views/admin/Shentishuju.vue') },
      { path: 'news', name: 'AdminNews', component: () => import('@/views/admin/News.vue') },
      { path: 'yinshijihua', name: 'AdminYinshijihua', component: () => import('@/views/admin/Yinshijihua.vue') },
      { path: 'announcement', name: 'AdminAnnouncement', component: () => import('@/views/admin/Announcement.vue') }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const userRole = localStorage.getItem('userRole')

  if (to.path.startsWith('/admin') && to.path !== '/admin/login') {
    if (!token || userRole !== '管理员') {
      next('/admin/login')
      return
    }
  }

  if (to.path === '/' || to.path === '/home') {
    if (!token) {
      next('/login')
      return
    }
  }

  next()
})

export default router
