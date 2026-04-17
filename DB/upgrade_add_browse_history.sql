-- 为个性化推荐功能添加用户浏览历史记录表
-- 执行此脚本前请确保已备份数据库

CREATE TABLE IF NOT EXISTS user_browse_history (
  id          varchar(64)  NOT NULL PRIMARY KEY COMMENT '主键ID',
  user_id     varchar(64)  NULL COMMENT '用户ID',
  cake_id     varchar(64)  NULL COMMENT '浏览的蛋糕ID',
  category    varchar(50)  NULL COMMENT '蛋糕分类',
  browse_time datetime     NULL COMMENT '浏览时间',
  create_time datetime     NULL COMMENT '创建时间',
  INDEX idx_user_id (user_id),
  INDEX idx_user_category (user_id, category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户浏览历史记录表';
