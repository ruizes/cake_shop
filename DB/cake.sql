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

create table seckill_cake
(
  id              varchar(64)     not null primary key,
  cake_id         varchar(64)     null comment '关联的蛋糕商品ID',
  cake_name       varchar(100)    null comment '蛋糕名称',
  cake_img        varchar(200)    null comment '蛋糕图片',
  seckill_price   double(10,2)    default '0.01' null comment '秒杀价格(1分钱)',
  original_price  double(10,2)    default '0.00' null comment '原价',
  stock_count     int             default '0' null comment '秒杀库存数量',
  start_time      datetime        null comment '秒杀开始时间',
  end_time        datetime        null comment '秒杀结束时间',
  status          varchar(20)     default 'INACTIVE' null comment '状态:ACTIVE活动中,INACTIVE未激活,ENDED已结束'
) comment '秒杀商品表';

create table seckill_order
(
  id               varchar(64)     not null primary key,
  seckill_cake_id  varchar(64)     null comment '秒杀商品ID',
  user_id          varchar(64)     null comment '用户ID',
  user_name        varchar(100)    null comment '用户名',
  cake_id          varchar(64)     null comment '蛋糕商品ID',
  cake_name        varchar(100)    null comment '蛋糕名称',
  price            double(10,2)    default '0.01' null comment '成交价格',
  quantity         int             default '1' null comment '购买数量',
  address          varchar(200)    null comment '收货地址',
  status           varchar(50)     default 'TO_BE_PAID' null comment '订单状态:TO_BE_PAID待付款,PAID已付款,CANCELED已取消',
  create_time      datetime        null comment '创建时间',
  pay_time         datetime        null comment '支付时间'
) comment '秒杀订单表';

create unique index uk_seckill_user on seckill_order(seckill_cake_id, user_id);

