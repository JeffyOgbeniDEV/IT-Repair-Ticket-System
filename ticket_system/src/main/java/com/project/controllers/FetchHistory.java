package com.project.controllers;

import com.project.model.History;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class FetchHistory {

    public static List<History> getAllHistory() {
        InputStream is = FetchHistory.class
                .getClassLoader()
                .getResourceAsStream("data/history.json");

        Type listType = new TypeToken<List<History>>(){}.getType();
        return new Gson().fromJson(new InputStreamReader(is), listType);
    }

    public static History getHistoryByReportID(String reportID) {
        for (History h : getAllHistory()) {
            if (reportID != null && reportID.equals(h.getReportID()))
 {
                return h;
            }
        }
        return null;
    }
}
