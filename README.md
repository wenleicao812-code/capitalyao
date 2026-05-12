# 个人运动健康管理系统

基于 Spring Boot + Vue 2 + MySQL 的个人运动健康管理系统，一比一还原论文初稿中的全部功能。

## 技术栈

- **后端**：Spring Boot 2.7 + MyBatis Plus + JWT + MySQL 8.0
- **前端**：Vue 2.7 + Element UI 2.15 + ECharts 5.4 + Axios
- **数据库**：MySQL 8.0

## 项目结构

```
health-management/
├── backend/          # Spring Boot 后端
│   ├── src/main/java/com/health/
│   │   ├── entity/      # 实体类 (10个)
│   │   ├── mapper/      # Mapper接口 (10个)
│   │   ├── controller/  # 控制器 (10个)
│   │   ├── config/      # 配置类
│   │   ├── utils/       # 工具类
│   │   └── interceptor/ # 拦截器
│   └── src/main/resources/
│       ├── application.yml
│       └── mapper/
├── frontend/         # Vue 2 前端
│   ├── src/
│   │   ├── views/
│   │   │   ├── user/     # 用户端页面 (10个)
│   │   │   └── admin/    # 管理端页面 (10个)
│   │   ├── router/       # 路由配置
│   │   ├── store/        # Vuex状态管理
│   │   └── api/          # API接口
│   └── public/
└── sql/              # 数据库脚本
    └── init.sql
```

## 功能模块

### 用户端（前台）
| 页面 | 功能 |
|------|------|
| 登录/注册 | 用户登录、注册、记住密码 |
| 首页 | 轮播图、系统简介、数据卡片、ECharts图表、健康资讯 |
| 个人中心 | 头像上传、信息修改 |
| 运动目标 | 设定每日运动目标 |
| 运动记录 | 录制运动、历史列表 |
| 身体数据 | 记录身高/体重/血压/血糖/BMI计算/趋势图 |
| 健康资讯 | 资讯列表、分类浏览、全文阅读、点赞收藏 |
| 运动计划 | 协同过滤算法推荐 |
| 饮食计划 | 每日三餐营养搭配推荐 |
| 论坛交流 | 发帖/评论 |

### 管理端（后台）
| 页面 | 功能 |
|------|------|
| 管理员登录 | 多端口登录 |
| 个人信息 | 查看修改管理员信息 |
| 用户管理 | 用户列表、添加/修改/删除/详情 |
| 运动项目管理 | CRUD运动项目 |
| 运动记录管理 | 查看所有用户运动记录 |
| 健康信息管理 | 查看所有用户身体数据 |
| 运动计划管理 | 查看用户运动计划 |
| 饮食计划管理 | 查看系统生成的饮食计划 |
| 健康资讯管理 | CRUD资讯文章 |
| 系统公告 | 系统公告管理 |

## 数据库表（23张）

yonghu(用户)、users(管理员)、token(登录令牌)、yundongleixing(运动类型)、yundongxinxi(运动项目)、yundongjilu(运动记录)、yundongmubiao(运动目标)、shentishuju(身体数据)、yinshifenlei(饮食分类)、yinshijilu(饮食记录)、yinshijihua(饮食计划)、newstype(资讯分类)、news(健康资讯)、forum(论坛帖子)、discussyundongxinxi(运动评论)、discussyinshixinxi(饮食评论)、storeup(收藏)、zonghepinggu(综合评估)、jiankangpinggu(健康评估)、messages(留言板)、config(系统配置)、system_announcement(系统公告)、friendlink(友情链接)

## 快速启动

### 1. 数据库
```bash
# 创建数据库并导入数据
mysql -u root -p < sql/init.sql
```

### 2. 后端
```bash
cd backend
# 修改 application.yml 中的数据库配置
mvn spring-boot:run
# 后端运行在 http://localhost:8080
```

### 3. 前端
```bash
cd frontend
npm install
npm run serve
# 前端运行在 http://localhost:8081
```

## 默认账号

- **管理员**：admin / 123456
- **测试用户**：1 / 123456

## 特色功能

- **协同过滤推荐算法**：基于用户画像和运动偏好推荐运动项目和饮食方案
- **ECharts 数据可视化**：首页数据卡片、运动类型分布饼图、体重变化趋势图
- **JWT 身份认证**：前后端分离安全认证
- **毛玻璃 UI 设计**：登录/注册页左侧3D方块装饰 + 右侧毛玻璃卡片

## 论文截图还原

全部 20 张系统截图已一比一还原：
- 用户登录/注册页（3D方块 + 毛玻璃卡片）
- 系统首页（轮播图 + 数据卡片 + ECharts图表）
- 个人中心（两列表单 + 头像上传）
- 运动目标/记录/身体数据（表格 + 添加编辑）
- 运动计划/饮食计划（卡片式推荐）
- 管理员登录/个人中心/用户管理（表格 + 操作列）
- 运动记录/健康信息/运动计划/饮食计划管理（详情 + 删除）
- 系统公告（表格 + 分页）
