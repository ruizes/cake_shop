package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Date;

@Table(name = "cake_base")
@Data
public class CakeBase extends IdEntity implements Serializable {

    @Column(name = "name")
    private String name;

    @Column(name = "flavor")
    private String flavor;

    @Column(name = "size")
    private String size;

    @Column(name = "size_value")
    private Integer sizeValue;

    @Column(name = "price")
    private Double price;

    @Column(name = "img")
    private String img;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private String status;

    @Column(name = "create_date")
    private Date createDate;

    @Column(name = "update_date")
    private Date updateDate;
}
