-- 会员积分功能数据库更新脚本
-- 1. 用户表添加积分字段
ALTER TABLE user ADD COLUMN points INT DEFAULT 0 COMMENT '会员积分';

-- 2. 蛋糕表添加积分兑换字段
ALTER TABLE cake ADD COLUMN points_exchange INT DEFAULT 0 COMMENT '兑换所需积分(0表示不可用积分兑换)';

-- 3. 积分流水表
CREATE TABLE IF NOT EXISTS points_record (
    id VARCHAR(64) NOT NULL PRIMARY KEY,
    user_id VARCHAR(64) NOT NULL COMMENT '用户ID',
    points INT DEFAULT 0 COMMENT '积分变动值(正数为获得,负数为消费)',
    type VARCHAR(20) COMMENT '类型:EARN(获得)/CONSUME(消费)',
    description VARCHAR(200) COMMENT '描述',
    order_id VARCHAR(64) COMMENT '关联订单ID',
    create_time DATETIME COMMENT '创建时间'
) COMMENT '积分流水表';

-- 4. 初始化一些蛋糕的积分兑换值示例
-- 假设:价格100积分兑换值设置一些蛋糕可以用积分兑换
UPDATE cake SET points_exchange = 100 WHERE id = (SELECT id FROM cake WHERE price >= 50 LIMIT 1);
