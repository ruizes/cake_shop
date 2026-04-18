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

    @Column(name = "diy_cake_id")
    private String diyCakeId;

    @Column(name = "is_diy")
    private Boolean isDiy;

    @Column(name = "diy_cake_detail")
    private String diyCakeDetail;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price")
    private Double price;

    @Column(name = "address")
    private String address;

    @Column(name = "create_date")
    private Date createDate;

    @Column(name = "update_date")
    private Date updateDate;

    private transient DiyCake diyCake;
    private transient Cake cake;

}