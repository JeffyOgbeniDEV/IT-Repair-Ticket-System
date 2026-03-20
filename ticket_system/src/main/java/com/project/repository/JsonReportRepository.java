package com.project.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.project.model.Report;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonReportRepository implements ReportRepository {

    private final String filePath;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public JsonReportRepository() {
        this.filePath = getFilePath();
    }

    private String getFilePath() {
        String baseDir = System.getProperty("user.dir");
        if (!baseDir.endsWith("ticket_system")) {
            baseDir = baseDir + "/ticket_system";
        }
        return baseDir + "/src/main/resources/data/history.json";
    }

    // แทน getExistingReports()
    @Override
public List<Report> getAll() {
    File file = new File(filePath);

    if (!file.exists()) return new ArrayList<>();

    try (FileReader reader = new FileReader(file)) {
        Type listType = new TypeToken<List<Report>>(){}.getType();
        List<Report> list = gson.fromJson(reader, listType);
        return list != null ? list : new ArrayList<>();
    } catch (IOException e) {
        e.printStackTrace();
        return new ArrayList<>();
    }
}

    // 🔥 แทน saveReportToHistory()
    @Override
    public void save(Report report) {
        List<Report> list = getAll();
        list.add(report);
        saveAll(list);
    }

    @Override
    public void saveAll(List<Report> reports) {
        try (FileWriter writer = new FileWriter(filePath, false);) {
            gson.toJson(reports, writer);
            System.out.println("Success FILE PATH: " + filePath);
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }

    @Override
    public Report findById(String id) {
        return getAll().stream()
                .filter(r -> r.getReportID().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void deleteById(String id) {
        List<Report> list = getAll();
        list.removeIf(r -> r.getReportID().equals(id));
        saveAll(list);
    }

    @Override
    public String generateNewId() {
        List<Report> reports = getAll();

        if (reports == null || reports.isEmpty()) {
            return "1";
        }

        int maxId = 0;

        for (Report r : reports) {
            try {
                int id = Integer.parseInt(r.getReportID());
                if (id > maxId) {
                    maxId = id;
                }
            } catch (NumberFormatException e) {
                // skip invalid id
            }
        }

        return String.valueOf(maxId + 1);
    }

    @Override
    public Report getHistoryByReportID(String reportID) {
        List<Report> reports = getAll();

        if (reportID == null || reportID.trim().isEmpty()) {
            return null;
        }

        for (Report r : reports) {
            if (reportID.equals(r.getReportID())) {
                return r;
            }
        }

        return null;
    }
}