/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartjournal; // 需与你的包名一致

import java.time.LocalDate;

/**
 * 日记业务服务类（示例：如何调用天气模块）
 */
public class JournalService {

    /**
     * 创建今日日记（自动关联天气）
     * @param userId 用户ID（用于关联用户日记文件）
     * @param content 日记内容
     * @return 完整的日记对象（含天气）
     */
    public Journal createTodayJournal(String userId, String content) {
        // 1. 调用天气工具类，获取今日天气（中文）
        String todayWeather = WeatherUtil.getTodayWeather();

        // 2. 构建日记对象（可根据你的Journal类调整字段）
        Journal journal = new Journal();
        journal.setDate(LocalDate.now()); // 今日日期
        journal.setUserId(userId);        // 关联用户
        journal.setContent(content);      // 日记内容
        journal.setWeather(todayWeather); // 自动填充天气
        journal.setMood("");              // 情绪字段后续由情绪模块填充

        // 3. 保存日记到文件（需实现FileUtil.saveJournal方法）
        FileUtil.saveJournal(journal);

        return journal;
    }

    // 测试：创建日记并打印结果
    public static void main(String[] args) {
        JournalService service = new JournalService();
        Journal journal = service.createTodayJournal("test1@example.com", "今天学习了Java API调用，收获满满！");
        System.out.println("日记创建成功：");
        System.out.println("日期：" + journal.getDate());
        System.out.println("天气：" + journal.getWeather());
        System.out.println("内容：" + journal.getContent());
    }
}
