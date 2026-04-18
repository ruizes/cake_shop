package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Table(name = "points_record")
@Data
public class PointsRecord extends IdEntity implements Serializable {

    @Column(name = "user_id")
    private String userId;

    @Column(name = "points")
    private Integer points;

    @Column(name = "type")
    private String type;

    @Column(name = "description")
    private String description;

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "create_time")
    private Date createTime;
}
