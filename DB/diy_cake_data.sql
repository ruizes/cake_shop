-- 插入蛋糕胚体数据
INSERT INTO cake_base (id, name, price, description, img, status) VALUES
('1', '经典戚风胚', 58.00, '松软细腻，口感轻盈', '/images/cake3.jpg', 'normal'),
('2', '巧克力胚', 68.00, '浓郁巧克力香味，口感醇厚', '/images/cake4.jpg', 'normal'),
('3', '抹茶胚', 72.00, '清香抹茶味，健康美味', '/images/cake5.jpg', 'normal');

-- 插入奶油数据
INSERT INTO cream (id, name, price, description, img, status) VALUES
('1', '原味奶油', 38.00, '经典原味，奶香浓郁', '/images/cake6.jpg', 'normal'),
('2', '巧克力奶油', 42.00, '浓郁巧克力味，口感丝滑', '/images/cake7.jpg', 'normal'),
('3', '草莓奶油', 45.00, '新鲜草莓味，酸甜可口', '/images/cake8.jpg', 'normal');

-- 插入装饰数据
INSERT INTO decoration (id, name, price, description, img, status) VALUES
('1', '草莓装饰', 12.00, '新鲜草莓，酸甜可口', '/images/pic1.jpg', 'normal'),
('2', '巧克力片', 15.00, '脆香巧克力片，口感丰富', '/images/pic2.jpg', 'normal'),
('3', '蓝莓装饰', 10.00, '新鲜蓝莓，营养丰富', '/images/pic3.jpg', 'normal'),
('4', '糖霜花朵', 18.00, '精美糖霜花朵，美观可口', '/images/pic4.jpg', 'normal'),
('5', '巧克力淋酱', 20.00, '浓郁巧克力淋酱，口感丝滑', '/images/pic5.jpg', 'normal');