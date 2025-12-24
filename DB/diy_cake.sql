-- 蛋糕胚体表
create table cake_base
(
    id varchar(64) not null primary key,
    name varchar(100) not null comment '胚体名称',
    price double(10,2) not null comment '价格',
    description varchar(200) null comment '描述',
    img varchar(200) null comment '图片地址',
    status varchar(20) default 'normal' null comment '状态:normal/disabled'
) comment '蛋糕胚体表';

-- 奶油表
create table cream
(
    id varchar(64) not null primary key,
    name varchar(100) not null comment '奶油名称',
    price double(10,2) not null comment '价格',
    description varchar(200) null comment '描述',
    img varchar(200) null comment '图片地址',
    status varchar(20) default 'normal' null comment '状态:normal/disabled'
) comment '奶油表';

-- 装饰表
create table decoration
(
    id varchar(64) not null primary key,
    name varchar(100) not null comment '装饰名称',
    price double(10,2) not null comment '价格',
    description varchar(200) null comment '描述',
    img varchar(200) null comment '图片地址',
    status varchar(20) default 'normal' null comment '状态:normal/disabled'
) comment '装饰表';

-- DIY蛋糕组合表
create table diy_cake
(
    id varchar(64) not null primary key,
    cake_base_id varchar(64) not null comment '关联蛋糕胚体id',
    cream_id varchar(64) not null comment '关联奶油id',
    decorations varchar(500) null comment '关联装饰id列表，逗号分隔',
    total_price double(10,2) not null comment '总价格',
    custom_message varchar(200) null comment '自定义留言',
    create_time datetime null comment '创建时间',
    create_user varchar(100) null comment '创建用户'
) comment 'DIY蛋糕组合表';