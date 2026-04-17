-- DIY蛋糕功能相关表

-- 蛋糕胚表
CREATE TABLE IF NOT EXISTS `cake_base` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '蛋糕胚名称（如：原味戚风、巧克力戚风等）',
  `flavor` varchar(50) NOT NULL COMMENT '口味',
  `size` varchar(20) NOT NULL COMMENT '尺寸（如：6寸, 8寸, 10寸等）',
  `size_value` int DEFAULT NULL COMMENT '尺寸数值（用于排序）',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态:normal/disabled',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='蛋糕胚表';

-- 蛋糕样式表（奶油样式、裱花样式等）
CREATE TABLE IF NOT EXISTS `cake_style` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '样式名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类（如：奶油样式、裱花样式等）',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态:normal/disabled',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='蛋糕样式表';

-- 蛋糕图案表
CREATE TABLE IF NOT EXISTS `cake_pattern` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '图案名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类（如：生日、节日、简约等）',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态:normal/disabled',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='蛋糕图案表';

-- 蛋糕装饰表（水果、巧克力、插件等）
CREATE TABLE IF NOT EXISTS `cake_decoration` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '装饰名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类（如：水果、巧克力、插件等）',
  `price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '价格',
  `img` varchar(200) DEFAULT NULL COMMENT '图片地址',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `status` varchar(20) DEFAULT 'normal' COMMENT '状态:normal/disabled',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='蛋糕装饰表';

-- DIY蛋糕组合表
CREATE TABLE IF NOT EXISTS `diy_cake` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL COMMENT '用户ID（如果是登录用户保存）',
  `name` varchar(200) DEFAULT 'DIY定制蛋糕' COMMENT 'DIY蛋糕名称',
  `cake_base_id` varchar(64) NOT NULL COMMENT '蛋糕胚ID',
  `cake_style_id` varchar(64) DEFAULT NULL COMMENT '蛋糕样式ID',
  `cake_pattern_id` varchar(64) DEFAULT NULL COMMENT '蛋糕图案ID',
  `decoration_ids` varchar(500) DEFAULT NULL COMMENT '装饰ID列表（逗号分隔）',
  `custom_text` varchar(200) DEFAULT NULL COMMENT '自定义文字',
  `special_request` varchar(500) DEFAULT NULL COMMENT '特殊要求',
  `total_price` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '总价',
  `preview_img` varchar(200) DEFAULT NULL COMMENT '预览图',
  `status` varchar(20) DEFAULT 'active' COMMENT '状态:active/deleted',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='DIY蛋糕组合表';

-- 修改购物车详情表，添加DIY蛋糕支持
ALTER TABLE `cart_detail` ADD COLUMN `diy_cake_id` varchar(64) DEFAULT NULL COMMENT 'DIY蛋糕ID' AFTER `cake_id`;
ALTER TABLE `cart_detail` ADD COLUMN `is_diy` tinyint(1) DEFAULT 0 COMMENT '是否DIY蛋糕' AFTER `diy_cake_id`;

-- 修改订单详情表，添加DIY蛋糕支持
ALTER TABLE `order_detail` ADD COLUMN `diy_cake_id` varchar(64) DEFAULT NULL COMMENT 'DIY蛋糕ID' AFTER `cake_id`;
ALTER TABLE `order_detail` ADD COLUMN `is_diy` tinyint(1) DEFAULT 0 COMMENT '是否DIY蛋糕' AFTER `diy_cake_id`;
ALTER TABLE `order_detail` ADD COLUMN `diy_cake_detail` text COMMENT 'DIY蛋糕详情（JSON格式）' AFTER `is_diy`;

-- 初始化蛋糕胚数据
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

-- 初始化蛋糕样式数据
INSERT INTO `cake_style` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('style001', '简约奶油', '奶油样式', 0.00, 'style_plain', '简约奶油抹面，干净大方', 'normal', NOW()),
('style002', '波浪奶油', '奶油样式', 20.00, 'style_wave', '波浪形奶油装饰，动感十足', 'normal', NOW()),
('style003', '玫瑰裱花', '裱花样式', 38.00, 'style_rose', '精美玫瑰花裱花，浪漫优雅', 'normal', NOW()),
('style004', '韩式裱花', '裱花样式', 58.00, 'style_korean', '韩式精美裱花，栩栩如生', 'normal', NOW()),
('style005', '简约线条', '奶油样式', 15.00, 'style_line', '简约线条装饰，现代感强', 'normal', NOW());

-- 初始化蛋糕图案数据
INSERT INTO `cake_pattern` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('pattern001', '生日快乐', '生日', 0.00, 'pattern_birthday', '经典生日快乐图案', 'normal', NOW()),
('pattern002', '爱心', '浪漫', 15.00, 'pattern_heart', '浪漫爱心图案', 'normal', NOW()),
('pattern003', '卡通小熊', '卡通', 25.00, 'pattern_bear', '可爱卡通小熊图案', 'normal', NOW()),
('pattern004', '圣诞节', '节日', 30.00, 'pattern_christmas', '圣诞节日主题图案', 'normal', NOW()),
('pattern005', '母亲节', '节日', 25.00, 'pattern_mother', '母亲节感恩主题', 'normal', NOW()),
('pattern006', '简约几何', '简约', 10.00, 'pattern_geo', '简约几何图形', 'normal', NOW());

-- 初始化蛋糕装饰数据
INSERT INTO `cake_decoration` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('dec001', '新鲜草莓', '水果', 18.00, 'dec_strawberry', '新鲜草莓切片装饰', 'normal', NOW()),
('dec002', '新鲜芒果', '水果', 15.00, 'dec_mango', '新鲜芒果果肉', 'normal', NOW()),
('dec003', '蓝莓', '水果', 20.00, 'dec_blueberry', '新鲜蓝莓点缀', 'normal', NOW()),
('dec004', '巧克力片', '巧克力', 12.00, 'dec_chocoslice', '黑巧克力薄片', 'normal', NOW()),
('dec005', '巧克力插件', '巧克力', 25.00, 'dec_choco', '精美巧克力装饰插件', 'normal', NOW()),
('dec006', '生日蜡烛', '插件', 5.00, 'dec_candle', '精美生日蜡烛', 'normal', NOW()),
('dec007', '金色插件', '插件', 15.00, 'dec_gold', '闪亮金色装饰插件', 'normal', NOW()),
('dec008', '糖珠', '装饰', 8.00, 'dec_sugar', '彩色糖珠装饰', 'normal', NOW());
