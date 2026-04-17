package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Data
@Table(name = "seckill_cake")
public class SeckillCake extends IdEntity implements Serializable {

    @Column(name = "cake_id")
    private String cakeId;

    @Column(name = "cake_name")
    private String cakeName;

    @Column(name = "cake_img")
    private String cakeImg;

    @Column(name = "seckill_price")
    private Double seckillPrice;

    @Column(name = "original_price")
    private Double originalPrice;

    @Column(name = "stock_count")
    private Integer stockCount;

    @Column(name = "start_time")
    private Date startTime;

    @Column(name = "end_time")
    private Date endTime;

    @Column(name = "status")
    private String status;

    @Transient
    private Cake cake;

}
