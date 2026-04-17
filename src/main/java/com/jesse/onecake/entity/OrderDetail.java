package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "order_detail")
@Data
public class OrderDetail extends IdEntity implements Serializable {

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "cake_id")
    private String cakeId;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price")
    private Double price;

    @Column(name = "address")
    private String address;

    @Column(name = "receiver")
    private String receiver;

    @Column(name = "receiver_phone")
    private String receiverPhone;

    @Column(name = "delivery_status")
    private String deliveryStatus;

    @Column(name = "delivery_time")
    private Date deliveryTime;

    @Column(name = "create_date")
    private Date createDate;

    @Column(name = "update_date")
    private Date updateDate;

}