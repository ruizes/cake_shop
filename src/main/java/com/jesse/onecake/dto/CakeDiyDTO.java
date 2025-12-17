package com.jesse.onecake.dto;

import lombok.Data;

import java.util.List;

@Data
public class CakeDiyDTO {

    /**
     * DIY蛋糕名称
     */
    private String name;

    /**
     * 胚体ID
     */
    private String baseId;

    /**
     * 奶油ID
     */
    private String creamId;

    /**
     * 装饰列表（装饰ID和数量）
     */
    private List<DecorationItemDTO> decorations;

    /**
     * 描述
     */
    private String description;

    @Data
    public static class DecorationItemDTO {
        private String decorationId;
        private Integer quantity;
    }
}
