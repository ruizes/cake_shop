-- ============================================
-- DIY蛋糕功能数据库初始化脚本
-- 编码: UTF-8 (无BOM)
-- 执行方式: mysql -u root -p --default-character-set=utf8mb4 onecake < init_all.sql
-- ============================================

-- ============================================
-- 1. 基础表结构 (来自cake.sql)
-- ============================================

-- 产品表
CREATE TABLE IF NOT EXISTS `cake` (
  `id` varchar(64) NOT NULL,
  `name` varchar(100) DEFAULT NULL COMMENT '蛋糕名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类',
  `price` double(10,2) DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `banner` varchar(20) DEFAULT NULL COMMENT '是否首页展示',
  `status` varchar(20) DEFAULT NULL COMMENT '状态:normal/disabled',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='产品表';

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` varchar(64) NOT NULL,
  `name` varchar(100) DEFAULT NULL,
  `age` int DEFAULT NULL,
  `username` varchar(150) DEFAULT NULL,
  `password` varchar(200) DEFAULT NULL,
  `group` varchar(40) DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `email` varchar(140) DEFAULT NULL,
  `phone` varchar(100) DEFAULT NULL,
  `address` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 订单表
CREATE TABLE IF NOT EXISTS `cake_order` (
  `id` varchar(64) NOT NULL,
  `user_id` varchar(64) DEFAULT NULL COMMENT '创建订单用户ID',
  `status` varchar(100) DEFAULT NULL COMMENT '订单状态',
  `receive_status` varchar(100) DEFAULT NULL COMMENT '送达状态',
  `delivery_id` varchar(64) DEFAULT NULL COMMENT '确认人id',
  `delivery_user` varchar(100) DEFAULT NULL COMMENT '确认人名称',
  `delivery_time` datetime DEFAULT NULL COMMENT '确认时间',
  `create_user` varchar(100) DEFAULT NULL COMMENT '创建订单人名称',
  `create_time` datetime DEFAULT NULL COMMENT '创建订单时间',
  `update_user` varchar(100) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `delivery_type` varchar(20) DEFAULT NULL COMMENT '配送方式',
  `delivery_fee` double(10,2) DEFAULT '0.00' COMMENT '配送费',
  `delivery_address` varchar(200) DEFAULT NULL COMMENT '配送地址',
  `receiver_name` varchar(100) DEFAULT NULL COMMENT '收货人姓名',
  `receiver_phone` varchar(100) DEFAULT NULL COMMENT '收货人电话',
  `delivery_note` varchar(500) DEFAULT NULL COMMENT '配送备注',
  `actual_delivery_time` datetime DEFAULT NULL COMMENT '实际送达时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 订单详情表
CREATE TABLE IF NOT EXISTS `order_detail` (
  `id` varchar(64) NOT NULL,
  `order_id` varchar(64) DEFAULT NULL COMMENT '关联订单表ID',
  `cake_id` varchar(64) DEFAULT NULL COMMENT '关联cake表id',
  `diy_cake_id` varchar(64) DEFAULT NULL COMMENT 'DIY蛋糕ID',
  `is_diy` tinyint(1) DEFAULT '0' COMMENT '是否DIY蛋糕',
  `diy_cake_detail` text COMMENT 'DIY蛋糕详情',
  `quantity` int DEFAULT NULL COMMENT '数量',
  `price` double(10,2) DEFAULT '0.00' COMMENT '总价',
  `address` varchar(100) DEFAULT NULL COMMENT '地址',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单详情表';

-- 购物车表
CREATE TABLE IF NOT EXISTS `cart` (
  `id` varchar(64) NOT NULL,
  `user_id` varchar(100) DEFAULT NULL COMMENT '创建购物车用户id',
  `create_user` varchar(100) DEFAULT NULL COMMENT '创建购物车用户',
  `create_date` datetime DEFAULT NULL COMMENT '创建购物车日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- 购物车详情表
CREATE TABLE IF NOT EXISTS `cart_detail` (
  `id` varchar(64) NOT NULL,
  `cart_id` varchar(64) DEFAULT NULL COMMENT '关联购物车表id',
  `cake_id` varchar(64) DEFAULT NULL COMMENT '关联商品id',
  `diy_cake_id` varchar(64) DEFAULT NULL COMMENT 'DIY蛋糕ID',
  `is_diy` tinyint(1) DEFAULT '0' COMMENT '是否DIY蛋糕',
  `quantity` int DEFAULT '0' COMMENT '数量',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车详情表';

-- ============================================
-- 2. DIY蛋糕功能表结构
-- ============================================

-- 蛋糕胚表
CREATE TABLE IF NOT EXISTS `cake_base` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '蛋糕胚名称',
  `flavor` varchar(50) NOT NULL COMMENT '口味',
  `size` varchar(20) NOT NULL COMMENT '尺寸',
  `size_value` int DEFAULT NULL COMMENT '尺寸数值',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='蛋糕胚表';

-- 蛋糕样式表
CREATE TABLE IF NOT EXISTS `cake_style` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '样式名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='蛋糕样式表';

-- 蛋糕图案表
CREATE TABLE IF NOT EXISTS `cake_pattern` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '图案名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='蛋糕图案表';

-- 蛋糕装饰表
CREATE TABLE IF NOT EXISTS `cake_decoration` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '装饰名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='蛋糕装饰表';

-- DIY蛋糕组合表
CREATE TABLE IF NOT EXISTS `diy_cake` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL COMMENT '用户ID',
  `name` varchar(200) DEFAULT 'DIY定制蛋糕' COMMENT 'DIY蛋糕名称',
  `cake_base_id` varchar(64) NOT NULL COMMENT '蛋糕胚ID',
  `cake_style_id` varchar(64) DEFAULT NULL COMMENT '蛋糕样式ID',
  `cake_pattern_id` varchar(64) DEFAULT NULL COMMENT '蛋糕图案ID',
  `decoration_ids` varchar(500) DEFAULT NULL COMMENT '装饰ID列表',
  `custom_text` varchar(200) DEFAULT NULL COMMENT '自定义文字',
  `special_request` varchar(500) DEFAULT NULL COMMENT '特殊要求',
  `total_price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '总价',
  `preview_img` varchar(200) DEFAULT NULL COMMENT '预览图',
  `status` varchar(20) DEFAULT 'active' COMMENT '状态',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='DIY蛋糕组合表';

-- ============================================
-- 3. 初始化数据
-- ============================================

-- 蛋糕胚数据
INSERT INTO `cake_base` (`id`, `name`, `flavor`, `size`, `size_value`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('base001', '原味戚风6寸', '原味', '6寸', 6, 68.00, 'cake_base_plain', '经典原味戚风蛋糕，口感松软细腻', 'normal', NOW()),
('base002', '原味戚风8寸', '原味', '8寸', 8, 98.00, 'cake_base_plain', '经典原味戚风蛋糕，口感松软细腻', 'normal', NOW()),
('base003', '原味戚风10寸', '原味', '10寸', 10, 138.00, 'cake_base_plain', '经典原味戚风蛋糕，口感松软细腻', 'normal', NOW()),
('base004', '巧克力戚风6寸', '巧克力', '6寸', 6, 78.00, 'cake_base_chocolate', '浓郁巧克力风味，入口即化', 'normal', NOW()),
('base005', '巧克力戚风8寸', '巧克力', '8寸', 8, 118.00, 'cake_base_chocolate', '浓郁巧克力风味，入口即化', 'normal', NOW()),
('base006', '巧克力戚风10寸', '巧克力', '10寸', 10, 168.00, 'cake_base_chocolate', '浓郁巧克力风味，入口即化', 'normal', NOW()),
('base007', '抹茶戚风6寸', '抹茶', '6寸', 6, 88.00, 'cake_base_matcha', '日式抹茶风味，清香淡雅', 'normal', NOW()),
('base008', '抹茶戚风8寸', '抹茶', '8寸', 8, 138.00, 'cake_base_matcha', '日式抹茶风味，清香淡雅', 'normal', NOW()),
('base009', '草莓戚风6寸', '草莓', '6寸', 6, 88.00, 'cake_base_strawberry', '新鲜草莓风味，酸甜可口', 'normal', NOW()),
('base010', '草莓戚风8寸', '草莓', '8寸', 8, 138.00, 'cake_base_strawberry', '新鲜草莓风味，酸甜可口', 'normal', NOW());

-- 蛋糕样式数据
INSERT INTO `cake_style` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('style001', '简约奶油', '奶油样式', 0.00, 'style_plain', '简约奶油抹面，干净大方', 'normal', NOW()),
('style002', '波浪奶油', '奶油样式', 20.00, 'style_wave', '波浪形奶油装饰，动感十足', 'normal', NOW()),
('style003', '玫瑰裱花', '裱花样式', 38.00, 'style_rose', '精美玫瑰花裱花，浪漫优雅', 'normal', NOW()),
('style004', '韩式裱花', '裱花样式', 58.00, 'style_korean', '韩式精美裱花，栩栩如生', 'normal', NOW()),
('style005', '简约线条', '奶油样式', 15.00, 'style_line', '简约线条装饰，现代感强', 'normal', NOW());

-- 蛋糕图案数据
INSERT INTO `cake_pattern` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('pattern001', '生日快乐', '生日', 0.00, 'pattern_birthday', '经典生日快乐图案', 'normal', NOW()),
('pattern002', '爱心', '浪漫', 15.00, 'pattern_heart', '浪漫爱心图案', 'normal', NOW()),
('pattern003', '卡通小熊', '卡通', 25.00, 'pattern_bear', '可爱卡通小熊图案', 'normal', NOW()),
('pattern004', '圣诞节', '节日', 30.00, 'pattern_christmas', '圣诞节日主题图案', 'normal', NOW()),
('pattern005', '母亲节', '节日', 25.00, 'pattern_mother', '母亲节感恩主题', 'normal', NOW()),
('pattern006', '简约几何', '简约', 10.00, 'pattern_geo', '简约几何图形', 'normal', NOW());

-- 蛋糕装饰数据
INSERT INTO `cake_decoration` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('dec001', '新鲜草莓', '水果', 18.00, 'dec_strawberry', '新鲜草莓切片装饰', 'normal', NOW()),
('dec002', '新鲜芒果', '水果', 15.00, 'dec_mango', '新鲜芒果果肉', 'normal', NOW()),
('dec003', '蓝莓', '水果', 20.00, 'dec_blueberry', '新鲜蓝莓点缀', 'normal', NOW()),
('dec004', '巧克力片', '巧克力', 12.00, 'dec_chocoslice', '黑巧克力薄片', 'normal', NOW()),
('dec005', '巧克力插件', '巧克力', 25.00, 'dec_choco', '精美巧克力装饰插件', 'normal', NOW()),
('dec006', '生日蜡烛', '插件', 5.00, 'dec_candle', '精美生日蜡烛', 'normal', NOW()),
('dec007', '金色插件', '插件', 15.00, 'dec_gold', '闪亮金色装饰插件', 'normal', NOW()),
('dec008', '糖珠', '装饰', 8.00, 'dec_sugar', '彩色糖珠装饰', 'normal', NOW());

-- ============================================
-- 初始化完成
-- ============================================
