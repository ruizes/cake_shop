package com.jesse.onecake.enums;

public enum DeliveryTypeEnum {
    TOGETHER("TOGETHER"),
    SEPARATE("SEPARATE");

    String value;

    DeliveryTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
