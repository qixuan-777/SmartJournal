/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartjournal; // 需与你的包名一致

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * 天气API调用底层类（无需修改，直接复用）
 * 封装GET请求，调用马来西亚开放天气数据API
 */
public class API {

    // 天气API地址（固定，无需修改）
    private static final String WEATHER_API_URL = "https://api.data.gov.my/weatherforecast";

    /**
     * 发送GET请求，获取API响应
     * @return API返回的JSON字符串（失败返回null）
     * @throws IOException 网络/IO异常
     */
    public String get() throws IOException {
        HttpURLConnection connection = null;
        BufferedReader reader = null;

        try {
            // 1. 创建URL连接
            URL url = new URL(WEATHER_API_URL);
            connection = (HttpURLConnection) url.openConnection();
            
            // 2. 配置请求参数
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000); // 连接超时5秒
            connection.setReadTimeout(5000);    // 读取超时5秒

            // 3. 检查响应码（200=成功）
            int responseCode = connection.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.err.println("API请求失败，响应码：" + responseCode);
                return null;
            }

            // 4. 读取响应内容
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            // 5. 返回完整响应
            return response.toString();

        } finally {
            // 6. 关闭资源
            if (reader != null) {
                reader.close();
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
    

