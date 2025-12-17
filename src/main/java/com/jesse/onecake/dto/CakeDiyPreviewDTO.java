package com.jesse.onecake.dto;

import lombok.Data;

import java.util.List;

@Data
public class CakeDiyPreviewDTO {

    /**
     * DIY蛋糕ID
     */
    private String id;

    /**
     * DIY蛋糕名称
     */
    private String name;

    /**
     * 胚体信息
     */
    private BaseInfoDTO baseInfo;

    /**
     * 奶油信息
     */
    private CreamInfoDTO creamInfo;

    /**
     * 装饰信息列表
     */
    private List<DecorationInfoDTO> decorationInfos;

    /**
     * 价格明细
     */
    private PriceDetailDTO priceDetail;

    /**
     * 总价格
     */
    private Double totalPrice;

    /**
     * 预览图片地址
     */
    private String previewImg;

    @Data
    public static class BaseInfoDTO {
        private String id;
        private String name;
        private String description;
        private Double price;
        private String img;
    }

    @Data
    public static class CreamInfoDTO {
        private String id;
        private String name;
        private String description;
        private Double price;
        private String color;
        private String img;
    }

    @Data
    public static class DecorationInfoDTO {
        private String id;
        private String name;
        private String description;
        private Double price;
        private String type;
        private String img;
        private Integer quantity;
        private Double totalPrice;
    }

    @Data
    public static class PriceDetailDTO {
        private Double basePrice;
        private Double creamPrice;
        private Double decorationsPrice;
        private Double totalPrice;
    }
}
