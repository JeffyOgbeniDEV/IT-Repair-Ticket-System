package com.project.model;

import com.google.gson.annotations.SerializedName;

public class Report {
    private String reportID;

    // ใช้ SerializedName เพื่อแมปกับ JSON ที่เป็น "eQuipmentID"
    @SerializedName("eQuipmentID")
    private String equipmentID;

    private String equipmentName;
    private String issueReported;
    private String issueID;
    private String reportedDate; // เก็บเป็น String ให้ตรงกับ JSON "yyyy-MM-dd"
    private String deadline;
    private String resolvedDate;
    private int daysToResolve;
    private String technicianID; // เพิ่มฟิลด์ที่ขาดไป
    private String reporterName;
    private String status;

    //สร้าง new Report()  Gson
    public Report() {
    }

    // 2. Parameterized Constructor
    public Report(String reportID, String equipmentID, String equipmentName,
            String issueReported, String issueID, String reportedDate,
            String deadline, String resolvedDate, int daysToResolve,
            String technicianID, String reporterName, String status) {
        this.reportID = reportID;
        this.equipmentID = equipmentID;
        this.equipmentName = equipmentName;
        this.issueReported = issueReported;
        this.issueID = issueID;
        this.reportedDate = reportedDate;
        this.deadline = deadline;
        this.resolvedDate = resolvedDate;
        this.daysToResolve = daysToResolve;
        this.technicianID = technicianID;
        this.reporterName = reporterName;
        this.status = status;
    }

    // --- Getters ---

    public String getReportID() {
        return reportID;
    }

    public void setReportID(String reportID) {
        this.reportID = reportID;
    }

    public String getEquipmentID() {
        return equipmentID;
    }

    public void setEquipmentID(String equipmentID) {
        this.equipmentID = equipmentID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getIssueReported() {
        return issueReported;
    }

    public void setIssueReported(String issueReported) {
        this.issueReported = issueReported;
    }

    public String getIssueID() {
        return issueID;
    }

    public void setIssueID(String issueID) {
        this.issueID = issueID;
    }

    public String getReportedDate() {
        return reportedDate;
    }

    public void setReportedDate(String reportedDate) {
        this.reportedDate = reportedDate;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getResolvedDate() {
        return resolvedDate;
    }

    public void setResolvedDate(String resolvedDate) {
        this.resolvedDate = resolvedDate;
    }

    public int getDaysToResolve() {
        return daysToResolve;
    }

    public void setDaysToResolve(int daysToResolve) {
        this.daysToResolve = daysToResolve;
    }

    public String getTechnicianID() {
        return technicianID;
    }

    public void setTechnicianID(String technicianID) {
        this.technicianID = technicianID;
    }

    public String getReporterName() {
        return reporterName;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}