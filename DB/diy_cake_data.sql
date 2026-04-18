-- 初始化DIY蛋糕功能数据 - UTF-8编码
-- 请确保使用以下方式执行：
-- mysql -u root -p --default-character-set=utf8mb4 onecake < diy_cake_data.sql

-- 蛋糕胚表数据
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

-- 蛋糕样式表数据
INSERT INTO `cake_style` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('style001', '简约奶油', '奶油样式', 0.00, 'style_plain', '简约奶油抹面，干净大方', 'normal', NOW()),
('style002', '波浪奶油', '奶油样式', 20.00, 'style_wave', '波浪形奶油装饰，动感十足', 'normal', NOW()),
('style003', '玫瑰裱花', '裱花样式', 38.00, 'style_rose', '精美玫瑰花裱花，浪漫优雅', 'normal', NOW()),
('style004', '韩式裱花', '裱花样式', 58.00, 'style_korean', '韩式精美裱花，栩栩如生', 'normal', NOW()),
('style005', '简约线条', '奶油样式', 15.00, 'style_line', '简约线条装饰，现代感强', 'normal', NOW());

-- 蛋糕图案表数据
INSERT INTO `cake_pattern` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('pattern001', '生日快乐', '生日', 0.00, 'pattern_birthday', '经典生日快乐图案', 'normal', NOW()),
('pattern002', '爱心', '浪漫', 15.00, 'pattern_heart', '浪漫爱心图案', 'normal', NOW()),
('pattern003', '卡通小熊', '卡通', 25.00, 'pattern_bear', '可爱卡通小熊图案', 'normal', NOW()),
('pattern004', '圣诞节', '节日', 30.00, 'pattern_christmas', '圣诞节日主题图案', 'normal', NOW()),
('pattern005', '母亲节', '节日', 25.00, 'pattern_mother', '母亲节感恩主题', 'normal', NOW()),
('pattern006', '简约几何', '简约', 10.00, 'pattern_geo', '简约几何图形', 'normal', NOW());

-- 蛋糕装饰表数据
INSERT INTO `cake_decoration` (`id`, `name`, `category`, `price`, `img`, `description`, `status`, `create_date`) VALUES
('dec001', '新鲜草莓', '水果', 18.00, 'dec_strawberry', '新鲜草莓切片装饰', 'normal', NOW()),
('dec002', '新鲜芒果', '水果', 15.00, 'dec_mango', '新鲜芒果果肉', 'normal', NOW()),
('dec003', '蓝莓', '水果', 20.00, 'dec_blueberry', '新鲜蓝莓点缀', 'normal', NOW()),
('dec004', '巧克力片', '巧克力', 12.00, 'dec_chocoslice', '黑巧克力薄片', 'normal', NOW()),
('dec005', '巧克力插件', '巧克力', 25.00, 'dec_choco', '精美巧克力装饰插件', 'normal', NOW()),
('dec006', '生日蜡烛', '插件', 5.00, 'dec_candle', '精美生日蜡烛', 'normal', NOW()),
('dec007', '金色插件', '插件', 15.00, 'dec_gold', '闪亮金色装饰插件', 'normal', NOW()),
('dec008', '糖珠', '装饰', 8.00, 'dec_sugar', '彩色糖珠装饰', 'normal', NOW());
