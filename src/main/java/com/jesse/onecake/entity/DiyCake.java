package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Table(name = "diy_cake")
@Data
public class DiyCake extends IdEntity implements Serializable {

    @Column(name = "user_id")
    private String userId;

    @Column(name = "name")
    private String name;

    @Column(name = "cake_base_id")
    private String cakeBaseId;

    @Column(name = "cake_style_id")
    private String cakeStyleId;

    @Column(name = "cake_pattern_id")
    private String cakePatternId;

    @Column(name = "decoration_ids")
    private String decorationIds;

    @Column(name = "custom_text")
    private String customText;

    @Column(name = "special_request")
    private String specialRequest;

    @Column(name = "total_price")
    private Double totalPrice;

    @Column(name = "preview_img")
    private String previewImg;

    @Column(name = "status")
    private String status;

    @Column(name = "create_date")
    private Date createDate;

    @Column(name = "update_date")
    private Date updateDate;

    private transient CakeBase cakeBase;
    private transient CakeStyle cakeStyle;
    private transient CakePattern cakePattern;
    private transient List<CakeDecoration> decorations;
}
