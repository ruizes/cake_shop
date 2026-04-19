package com.jesse.onecake.enums;

public enum DeliveryTypeEnum {
    SELF_PICKUP("SELF_PICKUP", "到店自取"),
    DELIVERY("DELIVERY", "外卖配送");

    private String value;
    private String description;

    DeliveryTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static DeliveryTypeEnum fromValue(String value) {
        for (DeliveryTypeEnum type : DeliveryTypeEnum.values()) {
            if (type.getValue().equals(value)) {
                return type;
            }
        }
        return null;
    }
}
