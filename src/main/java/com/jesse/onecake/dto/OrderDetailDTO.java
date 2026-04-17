package com.jesse.onecake.dto;

import lombok.Data;

@Data
public class OrderDetailDTO {
    private String cakeId;
    private Integer quantity;
    private String address;
    private String receiver;
    private String receiverPhone;
}
