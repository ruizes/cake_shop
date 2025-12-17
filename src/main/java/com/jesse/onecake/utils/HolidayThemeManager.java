package com.jesse.onecake.utils;

import com.jesse.onecake.enums.HolidayThemeEnum;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;

/**
 * 节日主题管理工具类
 * 根据当前日期自动判断节日和季节主题
 */
@Component
public class HolidayThemeManager {
    
    /**
     * 获取当前日期对应的节日/季节主题
     */
    public HolidayThemeEnum getCurrentTheme() {
        LocalDate today = LocalDate.now();
        MonthDay monthDay = MonthDay.from(today);
        
        // 检查节日主题（优先级高于季节主题）
        HolidayThemeEnum holidayTheme = checkHolidayTheme(monthDay);
        if (holidayTheme != null) {
            return holidayTheme;
        }
        
        // 检查季节主题
        return checkSeasonTheme(today.getMonth());
    }
    
    /**
     * 检查是否为特定节日主题
     */
    private HolidayThemeEnum checkHolidayTheme(MonthDay monthDay) {
        // 圣诞节 (12月20日 - 12月25日)
        if (isDateInRange(monthDay, MonthDay.of(12, 20), MonthDay.of(12, 25))) {
            return HolidayThemeEnum.CHRISTMAS;
        }
        
        // 新年 (1月1日 - 1月3日)
        if (isDateInRange(monthDay, MonthDay.of(1, 1), MonthDay.of(1, 3))) {
            return HolidayThemeEnum.NEW_YEAR;
        }
        
        // 情人节 (2月14日)
        if (monthDay.equals(MonthDay.of(2, 14))) {
            return HolidayThemeEnum.VALENTINE;
        }
        
        // 万圣节 (10月31日)
        if (monthDay.equals(MonthDay.of(10, 31))) {
            return HolidayThemeEnum.HALLOWEEN;
        }
        
        // 中秋节 (农历八月十五，这里简化为公历9月15日 - 10月15日之间)
        if (isDateInRange(monthDay, MonthDay.of(9, 15), MonthDay.of(10, 15))) {
            return HolidayThemeEnum.MID_AUTUMN;
        }
        
        return null;
    }
    
    /**
     * 检查季节主题
     */
    private HolidayThemeEnum checkSeasonTheme(Month month) {
        switch (month) {
            case MARCH:
            case APRIL:
            case MAY:
                return HolidayThemeEnum.SPRING;
            case JUNE:
            case JULY:
            case AUGUST:
                return HolidayThemeEnum.SUMMER;
            case SEPTEMBER:
            case OCTOBER:
            case NOVEMBER:
                return HolidayThemeEnum.AUTUMN;
            case DECEMBER:
            case JANUARY:
            case FEBRUARY:
                return HolidayThemeEnum.WINTER;
            default:
                return HolidayThemeEnum.DEFAULT;
        }
    }
    
    /**
     * 检查日期是否在指定范围内
     */
    private boolean isDateInRange(MonthDay date, MonthDay start, MonthDay end) {
        if (start.isBefore(end)) {
            return !date.isBefore(start) && !date.isAfter(end);
        } else {
            // 跨年度的范围（如12月到1月）
            return !date.isBefore(start) || !date.isAfter(end);
        }
    }
    
    /**
     * 根据主题代码获取主题CSS文件名
     */
    public String getThemeCssFileName(HolidayThemeEnum theme) {
        return "theme-" + theme.getCode() + ".css";
    }
    
    /**
     * 根据主题代码获取主题JavaScript文件名
     */
    public String getThemeJsFileName(HolidayThemeEnum theme) {
        return "theme-" + theme.getCode() + ".js";
    }
}