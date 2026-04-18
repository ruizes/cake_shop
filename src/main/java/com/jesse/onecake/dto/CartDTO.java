package com.jesse.onecake.dto;

import lombok.Data;

import java.util.Date;

@Data
public class CartDTO {

    private Integer id;

    private String name;

    private Integer quantity;

    private Double price;

    private String img;

    private String userId;

    private Double totalPrice;

    private Double originalPrice;

    private Double discountPrice;

    private Boolean isInDiscount;

    private Double discountAmount;

    private Double totalDiscountAmount;
}
