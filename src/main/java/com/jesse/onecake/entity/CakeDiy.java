package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class CakeDiy extends IdEntity implements Serializable {

    @Column(name = "user_id")
    private String userId;

    @Column(name = "base_id")
    private String baseId;

    @Column(name = "cream_id")
    private String creamId;

    @Column(name = "decorations")
    private String decorations;

    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "update_time")
    private Date updateTime;
}
