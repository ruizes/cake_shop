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

-- DIY蛋糕相关表
create table cake_diy_base
(
  id          varchar(64)  not null primary key,
  name        varchar(100) null comment '胚体名称',
  price       double(10,2) default '0.00' null comment '价格',
  img         varchar(200) null comment '图片地址',
  status      varchar(20)  null comment '状态:normal/disabled'
) comment 'DIY蛋糕胚体表';

create table cake_diy_cream
(
  id          varchar(64)  not null primary key,
  name        varchar(100) null comment '奶油名称',
  price       double(10,2) default '0.00' null comment '价格',
  img         varchar(200) null comment '图片地址',
  status      varchar(20)  null comment '状态:normal/disabled'
) comment 'DIY蛋糕奶油表';

create table cake_diy_decoration
(
  id          varchar(64)  not null primary key,
  name        varchar(100) null comment '装饰名称',
  price       double(10,2) default '0.00' null comment '价格',
  img         varchar(200) null comment '图片地址',
  status      varchar(20)  null comment '状态:normal/disabled'
) comment 'DIY蛋糕装饰表';

create table cake_diy
(
  id          varchar(64)  not null primary key,
  base_id     varchar(64)  null comment '关联胚体ID',
  cream_id    varchar(64)  null comment '关联奶油ID',
  decorations varchar(500) null comment '关联装饰ID列表(逗号分隔)',
  total_price double(10,2) default '0.00' null comment '总价',
  create_date datetime     null comment '创建时间'
) comment 'DIY蛋糕组合表';

-- 插入一些初始数据
insert into cake_diy_base (id, name, price, img, status) values ('1', '巧克力胚体', 50.00, 'cake-1914463_1920', 'normal');
insert into cake_diy_base (id, name, price, img, status) values ('2', '香草胚体', 40.00, 'cake-1954054_1920', 'normal');
insert into cake_diy_base (id, name, price, img, status) values ('3', '抹茶胚体', 45.00, 'strawberry-cake-3411553_1920', 'normal');

insert into cake_diy_cream (id, name, price, img, status) values ('1', '巧克力奶油', 20.00, 'swede-cakes-2123191_1920', 'normal');
insert into cake_diy_cream (id, name, price, img, status) values ('2', '草莓奶油', 25.00, 'plum-cake-984102_1920', 'normal');
insert into cake_diy_cream (id, name, price, img, status) values ('3', '蓝莓奶油', 22.00, 'tart-66107_1920', 'normal');

insert into cake_diy_decoration (id, name, price, img, status) values ('1', '草莓装饰', 5.00, 'waffles-1272957_1920', 'normal');
insert into cake_diy_decoration (id, name, price, img, status) values ('2', '蓝莓装饰', 6.00, 'macaron1', 'normal');
insert into cake_diy_decoration (id, name, price, img, status) values ('3', '巧克力片装饰', 8.00, 'pic1', 'normal');
insert into cake_diy_decoration (id, name, price, img, status) values ('4', '奶油花装饰', 10.00, 'pic2', 'normal');
insert into cake_diy_decoration (id, name, price, img, status) values ('5', '糖果装饰', 7.00, 'pic3', 'normal');
