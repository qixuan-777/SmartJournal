/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartjournal; // 需与你的包名一致

import java.io.IOException;

/**
 * 智能日记应用 - 天气模块工具类
 * 包含：API调用、JSON解析、马来语天气→中文映射
 * 依赖：API.java（需提前放入同包下）
 */
public class WeatherUtil {

    // 天气API调用工具类实例
    private static final API weatherApi = new API();

    /**
     * 核心方法：获取当日天气（中文）
     * @return 中文天气描述（失败返回「未知天气」）
     */
    public static String getTodayWeather() {
        try {
            // 1. 调用天气API获取原始响应
            String rawResponse = weatherApi.get();
            if (rawResponse == null || rawResponse.isEmpty()) {
                return "未知天气";
            }

            // 2. 解析响应，提取马来语天气
            String malayWeather = extractSummaryForecast(rawResponse);

            // 3. 映射为中文
            return mapMalayToChinese(malayWeather);

        } catch (IOException e) {
            // 捕获API调用/IO异常，返回默认值
            System.err.println("天气获取失败：" + e.getMessage());
            return "未知天气";
        }
    }

    /**
     * 解析API响应，提取summary_forecast字段（核心解析逻辑）
     * @param jsonResponse API返回的JSON字符串
     * @return 马来语天气摘要（失败返回空字符串）
     */
    private static String extractSummaryForecast(String jsonResponse) {
        // 关键：定位summary_forecast字段的位置（适配固定JSON格式）
        String key = "\"summary_forecast\":\"";
        int keyStartIndex = jsonResponse.indexOf(key);
        
        // 未找到字段，返回空
        if (keyStartIndex == -1) {
            return "";
        }

        // 截取字段值起始位置（跳过key本身）
        int valueStart = keyStartIndex + key.length();
        // 截取字段值结束位置（下一个双引号）
        int valueEnd = jsonResponse.indexOf("\"", valueStart);

        // 索引异常处理
        if (valueEnd == -1 || valueStart >= valueEnd) {
            return "";
        }

        // 返回提取的马来语天气
        return jsonResponse.substring(valueStart, valueEnd);
    }

    /**
     * 马来语天气 → 中文映射（覆盖马来西亚常用天气表述）
     * @param malayWeather 原始马来语天气
     * @return 中文天气描述（未匹配则返回原文）
     */
    private static String mapMalayToChinese(String malayWeather) {
        if (malayWeather == null || malayWeather.isEmpty()) {
            return "未知天气";
        }

        // 核心映射规则（可根据API返回补充）
        switch (malayWeather.trim()) {
            case "Ribut petir di beberapa tempat":
                return "部分地区有雷暴";
            case "Tiada hujan":
                return "无雨";
            case "Hujan ringan":
                return "小雨";
            case "Hujan sederhana":
                return "中雨";
            case "Hujan lebat":
                return "大雨";
            case "Angin kencang":
                return "大风";
            case "Awan tebal":
                return "多云";
            case "Cerah":
                return "晴朗";
            case "Kabus":
                return "雾霾";
            default:
                // 未匹配到的天气，返回原文（避免丢失信息）
                return malayWeather;
        }
    }

    // 测试方法：直接运行可验证天气模块是否正常
    public static void main(String[] args) {
        // 调用核心方法，打印结果
        String todayWeather = WeatherUtil.getTodayWeather();
        System.out.println("今日天气：" + todayWeather);
    }
}
