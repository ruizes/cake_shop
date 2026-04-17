-- 为订单表添加卡片祝福语相关字段
-- 执行此脚本前请确保已备份数据库

ALTER TABLE cake_order 
ADD COLUMN card_message VARCHAR(500) NULL COMMENT '卡片祝福语' AFTER update_time,
ADD COLUMN card_prompt VARCHAR(200) NULL COMMENT '用户输入的祝福语提示词' AFTER card_message;
