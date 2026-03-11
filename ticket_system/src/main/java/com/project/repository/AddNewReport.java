package com.project.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.project.model.Report;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class AddNewReport {

    private static final String FILE_PATH = getFilePath();

    private static String getFilePath() {
        String baseDir = System.getProperty("user.dir");
        if (!baseDir.endsWith("ticket_system")) {
            baseDir = baseDir + "/ticket_system";
        }
        
        return baseDir + "/src/main/resources/data/history.json";
    }
    
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void saveReportToHistory(Report newReport) {
        List<Report> historyList = getExistingReports();
        
        historyList.add(newReport);
        
        try (FileWriter writer = new FileWriter(new File(FILE_PATH))) {
            gson.toJson(historyList, writer);
            System.out.println("Save Report ID: " + newReport.getReportID() + " Success");
        } catch (IOException e) {
            System.err.println("Failed Save File: " + e.getMessage());
        }
    }

    public static List<Report> getExistingReports() {
        File file = new File(FILE_PATH);
        
        if (!file.exists()) {
            return new ArrayList<>(); 
        }
        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<Report>>(){}.getType();
            List<Report> historyList = gson.fromJson(reader, listType);
            
            return historyList != null ? historyList : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("X Read Reported list Failed!: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public boolean updateReport(String reportID, String equipmentID, String equipmentName, String issueReported, String issueID) {
        List<Report> historyList = getExistingReports();
        
        boolean found = false;
        for (Report report : historyList) {
            if (report.getReportID().equals(reportID)) {
                report.setEquipmentID(equipmentID);
                report.setEquipmentName(equipmentName);
                report.setIssueReported(issueReported);
                report.setIssueID(issueID);
                found = true;
                break;
            }
        }
        
        if (!found) {
            return false; 
        }
        
        try (FileWriter writer = new FileWriter(new File(getFilePath()))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(historyList, writer);
            System.out.println("Report ID: " + reportID + " updated successfully.");
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save updated report: " + e.getMessage());
            return false;
        }
    }
    public boolean updateStatusOnly(String reportID,String status) {
        List<Report> historyList = getExistingReports();
        
        boolean found = false;
        for (Report report : historyList) {
            if (report.getReportID().equals(reportID)) {
                report.setStatus(status);
                found = true;
                break;
            }
        }
        
        if (!found) {
            return false; 
        }
        
        try (FileWriter writer = new FileWriter(new File(getFilePath()))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(historyList, writer);
            System.out.println("Report ID: " + reportID + " updated successfully.");
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save updated report: " + e.getMessage());
            return false;
        }
    }

    public static boolean deleteReport(String reportID) {
        List<Report> historyList = getExistingReports();
        
        boolean removed = historyList.removeIf(report -> report.getReportID().equals(reportID));
        
        if (!removed) {
            return false; 
        }
        
        try (FileWriter writer = new FileWriter(new File(getFilePath()))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(historyList, writer);
            System.out.println("Report ID: " + reportID + " deleted successfully.");
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save after deletion: " + e.getMessage());
            return false;
        }
    }

}