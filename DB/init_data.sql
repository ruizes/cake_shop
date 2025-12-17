-- 初始化蛋糕数据
INSERT INTO cake (id, name, category, price, img, banner, status)
VALUES 
('1', '草莓鲜芝士蛋糕', '芝士蛋糕', 248.00, 'images/cake-1914463_1920.jpg', 'true', 'normal'),
('2', '抹茶慕斯蛋糕', '慕斯蛋糕', 228.00, 'images/cake-1954054_1920.jpg', 'true', 'normal'),
('3', '巧克力黑森林', '巧克力蛋糕', 268.00, 'images/strawberry-cake-3411553_1920.jpg', 'true', 'normal'),
('4', '蓝莓芝士蛋糕', '芝士蛋糕', 238.00, 'images/swede-cakes-2123191_1920.jpg', 'true', 'normal'),
('5', '芒果布丁蛋糕', '布丁蛋糕', 198.00, 'images/plum-cake-984102_1920.jpg', 'true', 'normal'),
('6', '提拉米苏蛋糕', '慕斯蛋糕', 258.00, 'images/tart-66107_1920.jpg', 'true', 'normal'),
('7', '香草奶油蛋糕', '奶油蛋糕', 218.00, 'images/waffles-1272957_1920.jpg', 'false', 'normal'),
('8', '柠檬芝士蛋糕', '芝士蛋糕', 228.00, 'images/cake3.jpg', 'false', 'normal'),
('9', '红丝绒蛋糕', '奶油蛋糕', 278.00, 'images/cake4.jpg', 'false', 'normal'),
('10', '榴莲慕斯蛋糕', '慕斯蛋糕', 288.00, 'images/cake5.jpg', 'false', 'normal');

-- 初始化用户数据（测试用）
INSERT INTO user (id, name, age, username, password, `group`, gender, email, phone)
VALUES 
('1', '张三', 25, 'zhangsan', '$2a$10$7JB720yubVS6xWjAg95TQOYxNnqKkFm5Qn0Z5Z5Z5Z5Z5Z5Z5Z5Z', 'ROLE_USER', '男', 'zhangsan@example.com', '13800138001'),
('2', '李四', 30, 'lisi', '$2a$10$7JB720yubVS6xWjAg95TQOYxNnqKkFm5Qn0Z5Z5Z5Z5Z5Z5Z5Z5Z', 'ROLE_ADMIN', '女', 'lisi@example.com', '13800138002');
