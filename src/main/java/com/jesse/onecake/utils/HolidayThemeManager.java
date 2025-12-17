package com.jesse.onecake.utils;

import com.jesse.onecake.enums.HolidayThemeEnum;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;

/**
 * 节日主题管理工具类
 * 根据当前日期自动判断并返回对应的节日主题
 */
@Component
public class HolidayThemeManager {
    
    /**
     * 获取当前日期对应的节日/季节主题
     */
    public HolidayThemeEnum getCurrentTheme() {
        LocalDate today = LocalDate.now();
        MonthDay monthDay = MonthDay.of(today.getMonth(), today.getDayOfMonth());
        
        // 检查特定节日
        if (isSpringFestival(today)) {
            return HolidayThemeEnum.SPRING_FESTIVAL;
        }
        
        if (isValentineDay(monthDay)) {
            return HolidayThemeEnum.VALENTINE;
        }
        
        if (isMidAutumnFestival(today)) {
            return HolidayThemeEnum.MID_AUTUMN;
        }
        
        if (isChristmasPeriod(today)) {
            return HolidayThemeEnum.CHRISTMAS;
        }
        
        if (isHalloween(monthDay)) {
            return HolidayThemeEnum.HALLOWEEN;
        }
        
        if (isNewYear(monthDay)) {
            return HolidayThemeEnum.NEW_YEAR;
        }
        
        // 根据月份判断季节
        Month month = today.getMonth();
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
     * 判断是否为春节（简化版，实际需要农历计算）
     * 这里简化处理，假设春节在1月21日到2月20日之间
     */
    private boolean isSpringFestival(LocalDate date) {
        Month month = date.getMonth();
        int day = date.getDayOfMonth();
        
        if (month == Month.JANUARY && day >= 21) {
            return true;
        }
        
        if (month == Month.FEBRUARY && day <= 20) {
            return true;
        }
        
        return false;
    }
    
    /**
     * 判断是否为情人节（2月14日）
     */
    private boolean isValentineDay(MonthDay monthDay) {
        return monthDay.equals(MonthDay.of(Month.FEBRUARY, 14));
    }
    
    /**
     * 判断是否为中秋节（简化版，实际需要农历计算）
     * 这里简化处理，假设中秋节在9月22日到10月21日之间
     */
    private boolean isMidAutumnFestival(LocalDate date) {
        Month month = date.getMonth();
        int day = date.getDayOfMonth();
        
        if (month == Month.SEPTEMBER && day >= 22) {
            return true;
        }
        
        if (month == Month.OCTOBER && day <= 21) {
            return true;
        }
        
        return false;
    }
    
    /**
     * 判断是否为圣诞节期间（12月15日到12月31日）
     */
    private boolean isChristmasPeriod(LocalDate date) {
        Month month = date.getMonth();
        int day = date.getDayOfMonth();
        
        return month == Month.DECEMBER && day >= 15;
    }
    
    /**
     * 判断是否为万圣节（10月31日）
     */
    private boolean isHalloween(MonthDay monthDay) {
        return monthDay.equals(MonthDay.of(Month.OCTOBER, 31));
    }
    
    /**
     * 判断是否为元旦（1月1日）
     */
    private boolean isNewYear(MonthDay monthDay) {
        return monthDay.equals(MonthDay.of(Month.JANUARY, 1));
    }
    
    /**
     * 根据主题代码获取主题配置
     */
    public HolidayThemeEnum getThemeByCode(String code) {
        return HolidayThemeEnum.getByCode(code);
    }
    
    /**
     * 获取所有可用的主题列表
     */
    public HolidayThemeEnum[] getAllThemes() {
        return HolidayThemeEnum.values();
    }
}