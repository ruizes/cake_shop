package com.jesse.onecake.enums;

/**
 * 节日/季节主题枚举类
 * 定义不同节日和季节的主题类型
 */
public enum HolidayThemeEnum {
    
    // 季节主题
    SPRING("spring", "春季主题", "春季花海背景"),
    SUMMER("summer", "夏季主题", "夏日海滩背景"),
    AUTUMN("autumn", "秋季主题", "秋日枫叶背景"),
    WINTER("winter", "冬季主题", "冬日雪景背景"),
    
    // 节日主题
    CHRISTMAS("christmas", "圣诞主题", "圣诞雪花动效"),
    NEW_YEAR("new_year", "新年主题", "新年烟花动效"),
    VALENTINE("valentine", "情人节主题", "浪漫爱心动效"),
    HALLOWEEN("halloween", "万圣节主题", "万圣节南瓜动效"),
    MID_AUTUMN("mid_autumn", "中秋节主题", "中秋月圆动效"),
    
    // 默认主题
    DEFAULT("default", "默认主题", "默认主题样式");
    
    private String code;
    private String name;
    private String description;
    
    HolidayThemeEnum(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * 根据代码获取枚举实例
     */
    public static HolidayThemeEnum getByCode(String code) {
        for (HolidayThemeEnum theme : values()) {
            if (theme.code.equals(code)) {
                return theme;
            }
        }
        return DEFAULT;
    }
}