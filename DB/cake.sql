create table cake
(
  id  varchar(64) not null primary key,
	name varchar(100) null comment '蛋糕名称',
	category varchar(50) null comment '分类',
	price double(10,2) default '0.00' null comment '价格',
	img varchar(200) null comment '图片地址',
  banner   varchar(20)  null comment '是否首页展示',
  status   varchar(20)  null comment '状态:normal/disabled'
)
comment '产品表';

create table user
(
	id       varchar(64)  not null
		primary key,
	name     varchar(100) null,
	age      int          null,
	username varchar(150) null,
	password varchar(200) null,
	`group`  varchar(40)  null,
	gender   varchar(20)  null,
	email    varchar(140) null,
	phone    varchar(100) null
)
	comment '用户表';

create table cake_order
(
  id          varchar(64)  not null primary key,
  user_id     varchar(64)  null comment '创建订单用户ID',
  status      varchar(100) null comment '订单状态 0:待确认,1:已确认,2:取消',
  receive_status      varchar(100) null comment '送达状态 NOT_RECEIVED:待收货,DELIVERING:送货中,RECEIVED:已收货',
  delivery_id    varchar(64)  null comment '确认人id',
  delivery_user  varchar(100) null comment '确认人名称',
  delivery_time  datetime     null comment '确认时间',
  create_user varchar(100) null comment '创建订单人名称',
  create_time datetime     null comment '创建订单时间',
  update_user    varchar(100) null,
  updateTime     datetime     null
) comment '订单表';


DROP TABLE IF EXISTS `order_detail`;
CREATE TABLE `order_detail` (
  `id` varchar(64) NOT NULL,
  `order_id` varchar(64) DEFAULT NULL COMMENT '关联订单表ID',
  `cake_id` varchar(64) DEFAULT NULL COMMENT '关联cake表id',
  `quantity` int(10) DEFAULT NULL COMMENT '数量',
  `price` double(10,2) DEFAULT '0.00' COMMENT '总价',
  `address` varchar(100) DEFAULT NULL COMMENT '地址',
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='订单详情表';

create table cart
(
  id          varchar(64)  not null primary key,
  user_id     varchar(100) null
  comment '创建购物车用户id',
  create_user varchar(100) null
  comment '创建购物车用户',
  create_date datetime     null
  comment '创建购物车日期'
)
  comment '购物车表';

create table cart_detail
(
  id          varchar(64)     not null primary key,
  cart_id     varchar(64)     null
  comment '关联购物车表id',
  cake_id     varchar(64)     null
  comment '关联商品id',
  quantity    int default '0' null
  comment '数量',
  create_date datetime        null,
  update_date datetime        null
) comment '购物车详情表';

-- 蛋糕胚体表
create table cake_base
(
  id  varchar(64) not null primary key,
  name varchar(100) not null comment '胚体名称',
  description varchar(200) null comment '描述',
  price double(10,2) default '0.00' not null comment '价格',
  img varchar(200) null comment '图片地址',
  status varchar(20) default 'normal' not null comment '状态:normal/disabled',
  create_time datetime null comment '创建时间',
  update_time datetime null comment '更新时间'
) comment '蛋糕胚体表';

-- 奶油表
create table cake_cream
(
  id  varchar(64) not null primary key,
  name varchar(100) not null comment '奶油名称',
  description varchar(200) null comment '描述',
  price double(10,2) default '0.00' not null comment '价格',
  color varchar(20) null comment '颜色',
  img varchar(200) null comment '图片地址',
  status varchar(20) default 'normal' not null comment '状态:normal/disabled',
  create_time datetime null comment '创建时间',
  update_time datetime null comment '更新时间'
) comment '奶油表';

-- 装饰表
create table cake_decoration
(
  id  varchar(64) not null primary key,
  name varchar(100) not null comment '装饰名称',
  description varchar(200) null comment '描述',
  price double(10,2) default '0.00' not null comment '价格',
  type varchar(50) null comment '装饰类型',
  img varchar(200) null comment '图片地址',
  status varchar(20) default 'normal' not null comment '状态:normal/disabled',
  max_quantity int default 5 null comment '最大使用数量',
  create_time datetime null comment '创建时间',
  update_time datetime null comment '更新时间'
) comment '装饰表';

-- DIY蛋糕配置表
create table cake_diy_config
(
  id  varchar(64) not null primary key,
  name varchar(100) not null comment 'DIY蛋糕名称',
  base_id varchar(64) not null comment '胚体ID',
  cream_id varchar(64) not null comment '奶油ID',
  total_price double(10,2) default '0.00' not null comment '总价格',
  img varchar(200) null comment '预览图片地址',
  description varchar(200) null comment '描述',
  status varchar(20) default 'normal' not null comment '状态:normal/disabled',
  create_time datetime null comment '创建时间',
  update_time datetime null comment '更新时间',
  foreign key (base_id) references cake_base(id),
  foreign key (cream_id) references cake_cream(id)
) comment 'DIY蛋糕配置表';

-- DIY蛋糕装饰关联表
create table cake_diy_decoration
(
  id  varchar(64) not null primary key,
  diy_config_id varchar(64) not null comment 'DIY配置ID',
  decoration_id varchar(64) not null comment '装饰ID',
  quantity int default 1 not null comment '数量',
  create_time datetime null comment '创建时间',
  foreign key (diy_config_id) references cake_diy_config(id),
  foreign key (decoration_id) references cake_decoration(id)
) comment 'DIY蛋糕装饰关联表';
