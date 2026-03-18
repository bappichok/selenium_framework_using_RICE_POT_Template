package com.enterprise.qa.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JsonDataReader {

    public static Object[][] getJsonData(String filePath) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> dataList = mapper.readValue(new File(filePath), 
                new TypeReference<List<Map<String, Object>>>() {});

            Object[][] testData = new Object[dataList.size()][1];
            for (int i = 0; i < dataList.size(); i++) {
                testData[i][0] = dataList.get(i);
            }
            return testData;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read JSON data from file: " + filePath);
        }
    }
}
