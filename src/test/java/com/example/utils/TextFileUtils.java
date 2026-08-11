package com.example.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TextFileUtils {

    // Ensure 'public static' and method name 'getTextData' are exact
    public static Object[][] getTextData(String filePath) {
        List<Object[]> dataList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] credentials = line.split(",");
                if (credentials.length == 2) {
                    dataList.add(new Object[]{credentials[0].trim(), credentials[1].trim()});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return dataList.toArray(new Object[0][0]);
    }
}