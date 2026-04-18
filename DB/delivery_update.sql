-- 外卖功能数据库更新脚本
-- 为订单表添加配送相关字段

-- 1. 为 cake_order 表添加配送相关字段
ALTER TABLE `cake_order` 
ADD COLUMN `delivery_type` VARCHAR(20) DEFAULT 'DELIVERY' COMMENT '配送类型：SELF_PICKUP(到店自取), DELIVERY(外卖配送)' AFTER `update_time`,
ADD COLUMN `delivery_fee` DOUBLE(10,2) DEFAULT 0.00 COMMENT '配送费' AFTER `delivery_type`,
ADD COLUMN `delivery_address` VARCHAR(200) NULL COMMENT '配送地址' AFTER `delivery_fee`,
ADD COLUMN `receiver_name` VARCHAR(50) NULL COMMENT '收货人姓名' AFTER `delivery_address`,
ADD COLUMN `receiver_phone` VARCHAR(20) NULL COMMENT '收货人电话' AFTER `receiver_name`,
ADD COLUMN `delivery_note` VARCHAR(500) NULL COMMENT '配送备注' AFTER `receiver_phone`,
ADD COLUMN `expected_delivery_time` DATETIME NULL COMMENT '预计送达时间' AFTER `delivery_note`,
ADD COLUMN `actual_delivery_time` DATETIME NULL COMMENT '实际送达时间' AFTER `expected_delivery_time`;

-- 2. 为 user 表添加 address 字段（如果不存在）
-- 注意：根据之前的代码查看，user 实体已经有 address 字段，但是数据库可能没有
-- 这里提供添加语句，如果已经存在可以忽略
-- ALTER TABLE `user` ADD COLUMN `address` VARCHAR(200) NULL COMMENT '收货地址' AFTER `phone`;

-- 3. 插入默认配送配置（可选）
-- 可以创建一个配置表来存储配送费规则等

-- 4. 更新现有订单的默认配送类型
UPDATE `cake_order` SET `delivery_type` = 'DELIVERY' WHERE `delivery_type` IS NULL;
