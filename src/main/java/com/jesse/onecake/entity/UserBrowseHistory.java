package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Date;

@Table(name = "user_browse_history")
@Data
public class UserBrowseHistory extends IdEntity implements Serializable {

    @Column(name = "user_id")
    private String userId;

    @Column(name = "cake_id")
    private String cakeId;

    @Column(name = "category")
    private String category;

    @Column(name = "browse_time")
    private Date browseTime;

    @Column(name = "create_time")
    private Date createTime;
}
