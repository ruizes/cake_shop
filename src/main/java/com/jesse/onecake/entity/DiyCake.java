package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class DiyCake extends IdEntity implements Serializable {

    @Column(name = "cake_base_id")
    private String cakeBaseId;

    @Column(name = "cream_id")
    private String creamId;

    @Column(name = "decorations")
    private String decorations;

    @Column(name = "total_price")
    private Double totalPrice;

    @Column(name = "custom_message")
    private String customMessage;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "create_user")
    private String createUser;

}