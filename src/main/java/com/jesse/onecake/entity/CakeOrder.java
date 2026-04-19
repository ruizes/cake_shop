package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "cake_order")
@Data
public class CakeOrder extends IdEntity implements Serializable {

    @Column(name = "user_id")
    private String userId;

    @Column(name = "status")
    private String status;

    @Column(name = "receive_status")
    private String receiveStatus;

    @Column(name = "delivery_id")
    private String deliveryId;

    @Column(name = "delivery_user")
    private String deliveryUser;

    @Column(name = "delivery_time")
    private Date deliveryTime;


    @Column(name = "create_user")
    private String createUser;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "update_user")
    private String updateUser;

    @Column(name = "update_time")
    private Date updateTime;

    @Column(name = "delivery_type")
    private String deliveryType;

    @Column(name = "delivery_fee")
    private Double deliveryFee;

    @Column(name = "delivery_address")
    private String deliveryAddress;

    @Column(name = "receiver_name")
    private String receiverName;

    @Column(name = "receiver_phone")
    private String receiverPhone;

    @Column(name = "delivery_note")
    private String deliveryNote;

    @Column(name = "expected_delivery_time")
    private Date expectedDeliveryTime;

    @Column(name = "actual_delivery_time")
    private Date actualDeliveryTime;

}