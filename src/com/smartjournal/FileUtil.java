/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartjournal; // 需与你的包名一致

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 文件操作工具类（保存日记到CSV文件）
 */
public class FileUtil {

    // 日记文件存储路径（项目根目录下的journals文件夹）
    private static final String JOURNAL_DIR = "journals/";

    /**
     * 保存日记到CSV文件（按用户分文件）
     * @param journal 日记对象
     */
    public static void saveJournal(Journal journal) {
        try {
            // 1. 创建journals目录（不存在则创建）
            Files.createDirectories(Paths.get(JOURNAL_DIR));

            // 2. 定义用户专属日记文件（如：journals/test1@example.com_journals.csv）
            String fileName = JOURNAL_DIR + journal.getUserId().replace("@", "_").replace(".", "_") + "_journals.csv";

            // 3. 写入日记数据（追加模式，UTF-8编码）
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
                // CSV格式：日期,用户ID,内容,天气,情绪
                String line = String.format("%s,%s,%s,%s,%s",
                        journal.getDate(),
                        journal.getUserId(),
                        journal.getContent().replace(",", "，"), // 替换逗号避免CSV格式错误
                        journal.getWeather(),
                        journal.getMood());
                writer.write(line);
                writer.newLine(); // 换行
            }

        } catch (IOException e) {
            System.err.println("日记保存失败：" + e.getMessage());
        }
    }
}
