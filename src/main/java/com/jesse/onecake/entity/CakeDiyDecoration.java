package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class CakeDiyDecoration extends IdEntity implements Serializable {

    @Column(name = "diy_config_id")
    private String diyConfigId;

    @Column(name = "decoration_id")
    private String decorationId;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "create_time")
    private Date createTime;
}
