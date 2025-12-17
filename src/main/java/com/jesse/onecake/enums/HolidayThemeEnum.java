package com.jesse.onecake.enums;

import lombok.Getter;

/**
 * 节日/季节主题枚举类
 * 定义不同节日和季节的主题配置
 */
@Getter
public enum HolidayThemeEnum {
    
    // 春季主题（3月-5月）
    SPRING("spring", "春季主题", "春暖花开，花海背景", "#FFB6C1", "#FF69B4"),
    
    // 夏季主题（6月-8月）
    SUMMER("summer", "夏季主题", "夏日清凉，海滩风情", "#87CEEB", "#4169E1"),
    
    // 秋季主题（9月-11月）
    AUTUMN("autumn", "秋季主题", "金秋丰收，枫叶飘落", "#FFA500", "#FF6347"),
    
    // 冬季主题（12月-2月）
    WINTER("winter", "冬季主题", "冬日雪景，雪花飘落", "#F0F8FF", "#4682B4"),
    
    // 春节主题（农历正月）
    SPRING_FESTIVAL("spring_festival", "春节主题", "新春快乐，红包拿来", "#FFD700", "#FF0000"),
    
    // 情人节主题（2月14日）
    VALENTINE("valentine", "情人节主题", "浪漫情人节，甜蜜爱恋", "#FF69B4", "#FF1493"),
    
    // 中秋节主题（农历八月十五）
    MID_AUTUMN("mid_autumn", "中秋节主题", "月圆人团圆，月饼飘香", "#FFD700", "#FFA500"),
    
    // 圣诞节主题（12月）
    CHRISTMAS("christmas", "圣诞节主题", "圣诞快乐，雪花飘落", "#FF6347", "#008000"),
    
    // 万圣节主题（10月31日）
    HALLOWEEN("halloween", "万圣节主题", "不给糖就捣蛋", "#FF8C00", "#8B4513"),
    
    // 元旦主题（1月1日）
    NEW_YEAR("new_year", "元旦主题", "新年快乐，万事如意", "#FFD700", "#00CED1"),
    
    // 默认主题
    DEFAULT("default", "默认主题", "经典主题，优雅简约", "#F5F5DC", "#D2691E");
    
    private final String code;       // 主题代码
    private final String name;       // 主题名称
    private final String description; // 主题描述
    private final String primaryColor; // 主题主色调
    private final String secondaryColor; // 主题辅助色
    
    HolidayThemeEnum(String code, String name, String description, String primaryColor, String secondaryColor) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }
    
    /**
     * 根据主题代码获取枚举实例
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