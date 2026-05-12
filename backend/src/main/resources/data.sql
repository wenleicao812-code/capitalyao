-- =====================================================
-- 个人运动健康管理系统 - 数据初始化脚本
-- 由 Spring Boot 自动执行 (data.sql)
-- =====================================================

-- 注意：Spring Boot 执行此脚本时已经连接到正确的数据库
-- 所以不需要 CREATE DATABASE 和 USE 语句

-- 1. 用户表 (yonghu)
CREATE TABLE IF NOT EXISTS yonghu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yonghuzhanghao VARCHAR(50) NOT NULL UNIQUE COMMENT '用户账号',
    mima VARCHAR(100) NOT NULL COMMENT '密码',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    touxiang VARCHAR(200) COMMENT '头像',
    shoujihao VARCHAR(20) COMMENT '手机号',
    xingbie VARCHAR(10) COMMENT '性别',
    nianling INT COMMENT '年龄',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='用户表';

-- 2. 管理员表 (users)
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    role VARCHAR(20) DEFAULT '管理员' COMMENT '角色',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='管理员表';

-- 3. 登录令牌表 (token)
CREATE TABLE IF NOT EXISTS token (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    userid BIGINT NOT NULL COMMENT '用户ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    tablename VARCHAR(50) COMMENT '表名',
    role VARCHAR(20) COMMENT '角色',
    token VARCHAR(500) NOT NULL COMMENT '令牌',
    expiratedtime TIMESTAMP COMMENT '过期时间',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='登录令牌表';

-- 4. 运动类型表 (yundongleixing)
CREATE TABLE IF NOT EXISTS yundongleixing (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yundongleixing VARCHAR(50) NOT NULL COMMENT '运动类型',
    image VARCHAR(200) COMMENT '类型图片',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='运动类型表';

-- 5. 运动项目信息表 (yundongxinxi)
CREATE TABLE IF NOT EXISTS yundongxinxi (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yundongxiangmu VARCHAR(100) NOT NULL COMMENT '运动项目',
    yundongleixing VARCHAR(50) COMMENT '运动类型',
    shiherenqun VARCHAR(100) COMMENT '适合人群',
    xiaohaoreliang VARCHAR(50) COMMENT '消耗热量',
    jianyishizhang VARCHAR(50) COMMENT '建议时长',
    yundongtupian VARCHAR(200) COMMENT '运动图片',
    thumbsupnum INT DEFAULT 0 COMMENT '赞数',
    crazilynum INT DEFAULT 0 COMMENT '踩数',
    clicktime TIMESTAMP COMMENT '最近点击时间',
    discussnum INT DEFAULT 0 COMMENT '评论数',
    storeupnum INT DEFAULT 0 COMMENT '收藏数',
    clicknum INT DEFAULT 0 COMMENT '点击数',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='运动项目信息表';

-- 6. 运动记录表 (yundongjilu)
CREATE TABLE IF NOT EXISTS yundongjilu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yundongmingcheng VARCHAR(100) COMMENT '运动名称',
    yundongleixing VARCHAR(50) COMMENT '运动类型',
    kaishishijian TIMESTAMP COMMENT '开始时间',
    jieshushijian TIMESTAMP COMMENT '结束时间',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    touxiang VARCHAR(200) COMMENT '头像',
    jilushijian TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '记录时间',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='运动记录表';

-- 7. 运动目标表 (yundongmubiao)
CREATE TABLE IF NOT EXISTS yundongmubiao (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yundongmingcheng VARCHAR(100) COMMENT '运动名称',
    yundongleixing VARCHAR(50) COMMENT '运动类型',
    mubiao VARCHAR(200) COMMENT '目标',
    kaishishijian TIMESTAMP COMMENT '开始时间',
    jieshushijian TIMESTAMP COMMENT '结束时间',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    touxiang VARCHAR(200) COMMENT '头像',
    guwenzhanghao VARCHAR(50) COMMENT '顾问账号',
    guwenxingming VARCHAR(50) COMMENT '顾问姓名',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='运动目标表';

-- 8. 身体数据表 (shentishuju)
CREATE TABLE IF NOT EXISTS shentishuju (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    xingbie VARCHAR(10) COMMENT '性别',
    nianling INT COMMENT '年龄',
    xinlv INT COMMENT '心率',
    xueya VARCHAR(20) COMMENT '血压',
    shengao DECIMAL(5,2) COMMENT '身高(m)',
    tizhong DECIMAL(5,2) COMMENT '体重(kg)',
    xuetang DECIMAL(5,2) COMMENT '血糖',
    xueyang INT COMMENT '血氧',
    celiangriqi TIMESTAMP COMMENT '测量日期',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='身体数据表';

-- 9. 饮食分类表 (yinshifenlei)
CREATE TABLE IF NOT EXISTS yinshifenlei (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yinshifenlei VARCHAR(50) NOT NULL COMMENT '饮食分类',
    image VARCHAR(200) COMMENT '分类图片',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='饮食分类表';

-- 10. 饮食记录表 (yinshijilu)
CREATE TABLE IF NOT EXISTS yinshijilu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    biaoti VARCHAR(100) COMMENT '标题',
    zaocan VARCHAR(200) COMMENT '早餐',
    wucan VARCHAR(200) COMMENT '午餐',
    wancan VARCHAR(200) COMMENT '晚餐',
    jiacan VARCHAR(200) COMMENT '加餐',
    dengjiriqi TIMESTAMP COMMENT '登记日期',
    tupian VARCHAR(200) COMMENT '图片',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='饮食记录表';

-- 11. 饮食计划表 (yinshijihua)
CREATE TABLE IF NOT EXISTS yinshijihua (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    yinshijihua VARCHAR(200) COMMENT '饮食计划',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    touxiang VARCHAR(200) COMMENT '头像',
    guwenzhanghao VARCHAR(50) COMMENT '顾问账号',
    guwenxingming VARCHAR(50) COMMENT '顾问姓名',
    fabushijian TIMESTAMP COMMENT '发布时间',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='饮食计划表';

-- 12. 资讯分类表 (newstype)
CREATE TABLE IF NOT EXISTS newstype (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    typename VARCHAR(50) NOT NULL COMMENT '分类名称',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='资讯分类表';

-- 13. 健康资讯表 (news)
CREATE TABLE IF NOT EXISTS news (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    introduction TEXT COMMENT '简介',
    typename VARCHAR(50) COMMENT '分类',
    name VARCHAR(50) COMMENT '发布人',
    headportrait VARCHAR(200) COMMENT '发布人头像',
    clicknum INT DEFAULT 0 COMMENT '点击次数',
    thumbsupnum INT DEFAULT 0 COMMENT '赞数',
    crazilynum INT DEFAULT 0 COMMENT '踩数',
    storeupnum INT DEFAULT 0 COMMENT '收藏数',
    picture VARCHAR(200) COMMENT '封面图',
    content LONGTEXT COMMENT '内容',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='健康资讯表';

-- 14. 论坛帖子表 (forum)
CREATE TABLE IF NOT EXISTS forum (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(200) COMMENT '帖子标题',
    content LONGTEXT COMMENT '内容',
    parentid BIGINT COMMENT '父节点ID',
    userid BIGINT COMMENT '用户ID',
    username VARCHAR(50) COMMENT '用户名',
    avatarurl VARCHAR(200) COMMENT '头像',
    isdone VARCHAR(10) COMMENT '是否完成',
    istop INT DEFAULT 0 COMMENT '是否置顶',
    toptime TIMESTAMP COMMENT '置顶时间',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='论坛帖子表';

-- 15. 运动信息评论表 (discussyundongxinxi)
CREATE TABLE IF NOT EXISTS discussyundongxinxi (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    refid BIGINT NOT NULL COMMENT '关联表ID',
    userid BIGINT COMMENT '用户ID',
    avatarurl VARCHAR(200) COMMENT '头像',
    nickname VARCHAR(50) COMMENT '昵称',
    content TEXT COMMENT '评论内容',
    reply TEXT COMMENT '回复',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='运动信息评论表';

-- 16. 饮食信息评论表 (discussyinshixinxi)
CREATE TABLE IF NOT EXISTS discussyinshixinxi (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    refid BIGINT NOT NULL COMMENT '关联表ID',
    userid BIGINT COMMENT '用户ID',
    avatarurl VARCHAR(200) COMMENT '头像',
    nickname VARCHAR(50) COMMENT '昵称',
    content TEXT COMMENT '评论内容',
    reply TEXT COMMENT '回复',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='饮食信息评论表';

-- 17. 收藏表 (storeup)
CREATE TABLE IF NOT EXISTS storeup (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    userid BIGINT NOT NULL COMMENT '用户ID',
    refid BIGINT COMMENT '关联ID',
    tablename VARCHAR(50) COMMENT '表名',
    name VARCHAR(200) COMMENT '名称',
    picture VARCHAR(200) COMMENT '图片',
    type VARCHAR(20) DEFAULT '1' COMMENT '类型(1收藏/21赞/22踩/31竞拍/41关注)',
    inteltype VARCHAR(50) COMMENT '推荐类型',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='收藏表';

-- 18. 综合评估表 (zonghepinggu)
CREATE TABLE IF NOT EXISTS zonghepinggu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    pingguxiangmu VARCHAR(100) COMMENT '评估项目',
    pingguneirong TEXT COMMENT '评估内容',
    jiankangtiyi TEXT COMMENT '健康提议',
    pingshijian TIMESTAMP COMMENT '评估时间',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    yishizhanghao VARCHAR(50) COMMENT '医师账号',
    yishixingming VARCHAR(50) COMMENT '医师姓名',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='综合评估表';

-- 19. 健康评估表 (jiankangpinggu)
CREATE TABLE IF NOT EXISTS jiankangpinggu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    pingguxiangmu VARCHAR(100) COMMENT '评估项目',
    pingguzhibiao TEXT COMMENT '评估指标',
    pinggujieguo VARCHAR(50) COMMENT '评估结果',
    jiankangjianyi TEXT COMMENT '健康建议',
    pingshijian TIMESTAMP COMMENT '评估时间',
    yonghuzhanghao VARCHAR(50) COMMENT '用户账号',
    yonghuxingming VARCHAR(50) COMMENT '用户姓名',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='健康评估表';

-- 20. 留言板表 (messages)
CREATE TABLE IF NOT EXISTS messages (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    userid BIGINT COMMENT '用户ID',
    username VARCHAR(50) COMMENT '用户名',
    avatarurl VARCHAR(200) COMMENT '头像',
    content TEXT COMMENT '留言内容',
    reply TEXT COMMENT '回复',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='留言板表';

-- 21. 系统配置表 (config)
CREATE TABLE IF NOT EXISTS config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(100) COMMENT '配置名称',
    value TEXT COMMENT '配置值',
    url VARCHAR(200) COMMENT '链接',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='系统配置表';

-- 22. 系统公告表 (system_announcement)
CREATE TABLE IF NOT EXISTS system_announcement (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(200) COMMENT '标题',
    content TEXT COMMENT '内容',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='系统公告表';

-- 23. 友情链接表 (friendlink)
CREATE TABLE IF NOT EXISTS friendlink (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(100) COMMENT '网站名称',
    picture VARCHAR(200) COMMENT '网站Logo',
    url VARCHAR(200) COMMENT '网站链接',
    addtime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='友情链接表';

-- ============================================
-- 初始数据 (仅在表为空时插入)
-- ============================================

-- 管理员账号 (密码: admin) - MD5: e10adc3949ba59abbe56e057f20f883e
INSERT IGNORE INTO users (username, password, role) VALUES 
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员');

-- 测试用户 (密码: 123456) - MD5: e10adc3949ba59abbe56e057f20f883e
INSERT IGNORE INTO yonghu (yonghuzhanghao, mima, yonghuxingming, xingbie, nianling, shoujihao) VALUES 
('1', 'e10adc3949ba59abbe56e057f20f883e', '张三', '男', 36, '13111111111'),
('008', 'e10adc3949ba59abbe56e057f20f883e', '吴芳', '男', 50, '13456789012'),
('012', 'e10adc3949ba59abbe56e057f20f883e', '朱峰', '女', 36, '13490123456'),
('004', 'e10adc3949ba59abbe56e057f20f883e', '陈曦', '男', 38, '13478901234');

-- 运动类型
INSERT IGNORE INTO yundongleixing (yundongleixing) VALUES 
('跑步'), ('游泳'), ('骑行'), ('瑜伽'), ('健身'), ('球类运动'), ('攀岩'), ('徒步');

-- 饮食分类
INSERT IGNORE INTO yinshifenlei (yinshifenlei) VALUES 
('早餐'), ('午餐'), ('晚餐'), ('加餐'), ('减脂餐'), ('增肌餐'), ('素食');

-- 资讯分类
INSERT IGNORE INTO newstype (typename) VALUES 
('运动知识'), ('健康饮食'), ('心理健康'), ('疾病预防'), ('养生资讯');

-- 系统公告
INSERT IGNORE INTO system_announcement (title, content) VALUES 
('系统公告', '欢迎使用个人运动健康管理系统！');

-- 运动项目示例
INSERT IGNORE INTO yundongxinxi (yundongxiangmu, yundongleixing, shiherenqun, xiaohaoreliang, jianyishizhang) VALUES 
('慢跑', '跑步', '所有人群', '300-500千卡/小时', '30-60分钟'),
('自由泳', '游泳', '关节不适人群', '400-700千卡/小时', '30-45分钟'),
('山地骑行', '骑行', '中青年人群', '350-600千卡/小时', '45-90分钟'),
('哈他瑜伽', '瑜伽', '女性及压力大人群', '150-250千卡/小时', '45-60分钟'),
('HIIT训练', '健身', '有运动基础人群', '500-800千卡/小时', '20-30分钟'),
('篮球', '球类运动', '青少年及青年', '400-600千卡/小时', '60-90分钟'),
('室内攀岩', '攀岩', '追求挑战人群', '450-700千卡/小时', '30-60分钟'),
('户外徒步', '徒步', '中老年人群', '250-400千卡/小时', '60-120分钟');

-- 运动记录示例
INSERT IGNORE INTO yundongjilu (yundongmingcheng, yundongleixing, kaishishijian, jieshushijian, yonghuzhanghao, yonghuxingming) VALUES 
('跑步', '燃脂慢跑计划', '2025-11-17 21:30:02', '2025-11-17 21:30:02', '1', '张三'),
('上肢力量挑战', '攀岩', '2025-11-17 21:22:25', '2025-11-17 21:22:25', '008', '吴芳'),
('水中心肺强化', '游泳', '2025-11-17 21:22:25', '2025-11-17 21:22:25', '012', '朱峰');

-- 身体数据示例
INSERT IGNORE INTO shentishuju (yonghuzhanghao, yonghuxingming, xingbie, nianling, shengao, tizhong, xueya, xinlv, xuetang, xueyang, celiangriqi) VALUES 
('1', '张三', '男', 36, 1.65, 45, '120/70', 72, 5.5, 97, '2025-11-17 21:30:45'),
('008', '吴芳', '男', 50, 1.73, 45, '118/67', 70, 5.0, 99, '2025-11-17 21:22:22'),
('012', '朱峰', '女', 36, 1.68, 62, '120/66', 66, 4.9, 99, '2025-11-17 21:22:22'),
('004', '陈曦', '男', 38, 1.79, 88, '142/86', 86, 6.7, 94, '2025-11-17 21:22:22');

-- 运动目标示例
INSERT IGNORE INTO yundongmubiao (yundongmingcheng, yundongleixing, mubiao, kaishishijian, jieshushijian, yonghuzhanghao, yonghuxingming, guwenzhanghao, guwenxingming) VALUES 
('跑步', '燃脂慢跑计划', '每周3次，每次30分钟', '2025-11-17 21:30:02', '2025-11-17 21:30:02', '1', '张三', '1', '李响'),
('HIIT', '提升耐力', '每周2次，每次20分钟', '2025-11-17 21:22:25', '2025-11-17 21:22:25', '1', '张三', '116', '马子轩'),
('攀岩', '强化上肢力量', '每周1次，每次45分钟', '2025-11-17 21:22:25', '2025-11-17 21:22:25', '008', '吴芳', '119', '吴佳怡'),
('游泳', '提升心肺功能', '每周2次，每次40分钟', '2025-11-17 21:22:25', '2025-11-17 21:22:25', '012', '朱峰', '112', '陈浩然');

-- 饮食计划示例
INSERT IGNORE INTO yinshijihua (yinshijihua, yonghuzhanghao, yonghuxingming, guwenzhanghao, guwenxingming, fabushijian) VALUES 
('低碳水减脂餐计划', '1', '张三', '1', '李响', '2025-11-17 21:35:09'),
('高蛋白增肌餐计划', '008', '吴芳', '116', '马子轩', '2025-11-17 21:35:09');

-- 健康资讯示例
INSERT IGNORE INTO news (title, introduction, typename, name, picture, content) VALUES 
('科学跑步指南：如何制定适合自己的跑步计划', '跑步是最简单有效的有氧运动之一，但如何科学跑步避免受伤？本文将为您详细介绍...', '运动知识', '健康专家', 'https://picsum.photos/400/300?random=1', '<p>跑步是最受欢迎的有氧运动之一...</p>'),
('均衡饮食：打造健康餐桌的五大原则', '合理的饮食结构是健康的基础。了解五大饮食原则，让您的每一餐都营养均衡...', '健康饮食', '营养师', 'https://picsum.photos/400/300?random=2', '<p>均衡饮食是维持身体健康的关键...</p>'),
('压力管理与心理健康：现代人的生活必修课', '在快节奏的现代生活中，压力无处不在。学会管理压力，保持心理健康...', '心理健康', '心理咨询师', 'https://picsum.photos/400/300?random=3', '<p>压力是现代人面临的普遍问题...</p>');
