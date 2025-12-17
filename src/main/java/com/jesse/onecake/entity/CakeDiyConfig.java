package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class CakeDiyConfig extends IdEntity implements Serializable {

    @Column(name = "name")
    private String name;

    @Column(name = "base_id")
    private String baseId;

    @Column(name = "cream_id")
    private String creamId;

    @Column(name = "total_price")
    private Double totalPrice;

    @Column(name = "img")
    private String img;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private String status;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "update_time")
    private Date updateTime;
}
