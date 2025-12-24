/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartjournal; // 需与你的包名一致

import java.time.LocalDate;

/**
 * 日记实体类（存储日记核心数据）
 */
public class Journal {
    private LocalDate date;    // 日记日期
    private String userId;     // 关联用户ID（邮箱）
    private String content;    // 日记内容
    private String weather;    // 当日天气
    private String mood;       // 情绪标签（POSITIVE/NEGATIVE）

    // 空构造器
    public Journal() {}

    // Getter & Setter（必须，用于赋值/取值）
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }
}
