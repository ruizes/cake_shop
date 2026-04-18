-- 机会商品功能数据库更新脚本
-- 此脚本用于添加机会商品相关字段

-- 1. 为 cake 表添加机会商品相关字段
ALTER TABLE cake ADD COLUMN is_opportunity varchar(20) DEFAULT 'false' COMMENT '是否为机会商品: true/false';
ALTER TABLE cake ADD COLUMN discount_price double(10,2) DEFAULT '0.00' COMMENT '折扣价格';
ALTER TABLE cake ADD COLUMN discount_start_hour int DEFAULT 20 COMMENT '折扣开始时间(小时)';
ALTER TABLE cake ADD COLUMN discount_end_hour int DEFAULT 24 COMMENT '折扣结束时间(小时)';

-- 2. 为 order_detail 表添加折扣相关字段（用于记录订单历史中的折扣信息）
ALTER TABLE order_detail ADD COLUMN original_price double(10,2) DEFAULT '0.00' COMMENT '商品原价';
ALTER TABLE order_detail ADD COLUMN discount_price double(10,2) DEFAULT '0.00' COMMENT '商品折扣价';
ALTER TABLE order_detail ADD COLUMN is_opportunity varchar(20) DEFAULT 'false' COMMENT '是否为机会商品';

-- 3. 示例：将某个商品设置为机会商品
-- UPDATE cake SET is_opportunity = 'true', discount_price = 88.00, discount_start_hour = 20, discount_end_hour = 24 WHERE id = '你的商品ID';
