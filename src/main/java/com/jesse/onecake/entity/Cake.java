package com.jesse.onecake.entity;

import com.jesse.onecake.entity.base.IdEntity;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalTime;

@Data
public class Cake extends IdEntity implements Serializable {

    @Column(name = "name")
    private String name;

    @Column(name = "category")
    private String category;

    @Column(name = "price")
    private Double price;

    @Column(name = "img")
    private String img;

    @Column(name = "banner")
    private String banner;

    @Column(name = "status")
    private String status;

    @Column(name = "is_opportunity")
    private String isOpportunity;

    @Column(name = "discount_price")
    private Double discountPrice;

    @Column(name = "discount_start_hour")
    private Integer discountStartHour;

    @Column(name = "discount_end_hour")
    private Integer discountEndHour;

    public boolean isOpportunityProduct() {
        return "true".equals(this.isOpportunity);
    }

    public boolean isInDiscountTime() {
        if (!isOpportunityProduct()) {
            return false;
        }
        if (discountStartHour == null || discountEndHour == null) {
            return false;
        }
        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();
        
        if (discountStartHour < discountEndHour) {
            return currentHour >= discountStartHour && currentHour < discountEndHour;
        } else {
            return currentHour >= discountStartHour || currentHour < discountEndHour;
        }
    }

    public Double getCurrentPrice() {
        if (isInDiscountTime() && discountPrice != null && discountPrice > 0) {
            return discountPrice;
        }
        return this.price;
    }

    public Double getDiscountAmount() {
        if (isInDiscountTime() && discountPrice != null && discountPrice > 0 && this.price != null) {
            return this.price - this.discountPrice;
        }
        return 0.0;
    }

    @Column(name = "points_exchange")
    private Integer pointsExchange;
}