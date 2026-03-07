package com.project.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

// เอา import com.project.service.IssueService; ออกเพราะในไฟล์ Model ไม่จำเป็นต้องเรียกใช้ Service ครับ

public class Members {
    private String memberID;
    private String name;
    private String skill;
    private String level;
    private int queue;
    private String username;
    private String password;
    private String role;

    // สำหรับเก็บรายการงานที่ได้รับมอบหมาย
    private List<AssignedReport> assignedReports;

    public List<AssignedReport> getAssignedReports() {
        if (assignedReports == null) {
            assignedReports = new ArrayList<>();
        }
        return assignedReports;
    }

    public void setAssignedReports(List<AssignedReport> assignedReports) {
        this.assignedReports = assignedReports;
    }

    // --- Getters และ Setters ของข้อมูลสมาชิก ---

    public String getMemberID() { return memberID; }
    public void setMemberID(String memberID) { this.memberID = memberID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public int getQueue() { return queue; }
    public void setQueue(int queue) { this.queue = queue; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }


    // --- Inner Class AssignedReport (ยุบรวมให้เหลือคลาสเดียว) ---
    public static class AssignedReport {
        private int reportID;
        private int priority;

        // Constructor สำหรับใส่ข้อมูลตอนสร้าง Object
        public AssignedReport(int reportID, int priority) {
            this.reportID = reportID;
            this.priority = priority;
        }

        // Getters และ Setters ของรายงานที่ได้รับมอบหมาย
        public int getReportID() {
            return reportID;
        }

        public void setReportID(int reportID) {
            this.reportID = reportID;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }
    }
}