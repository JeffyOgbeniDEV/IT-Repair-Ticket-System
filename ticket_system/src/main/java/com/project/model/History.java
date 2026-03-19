package com.project.model;

import com.toedter.calendar.JDateChooser;
import java.util.Date;

public class History {
    private String reportID;
    private String eQuipmentID;
    private String equipmentName;
    private String issueReported;
    private String issueID;
    private String reportedDate;
    private Date deadline;
    private String resolvedDate;
    private int daysToResolve;
    private String technicianID;
    private String reporterName;
    private String status;

    // getters
    public String getReportID() {
        return reportID;
    }

    public String getEquipmentID() {
        return eQuipmentID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getIssueReported() {
        return issueReported;
    }

    public String getIssueID() {
        return issueID;
    }

    public String getReportedDate() {
        return reportedDate;
    }

    public Date getDeadline() {
        return deadline;
    }

    public String getResolvedDate() {
        return resolvedDate;
    }

    public int getDaysToResolve() {
        return daysToResolve;
    }

    public String getTechnicianID() {
        return technicianID;
    }

    public String getReporterName() {
        return reporterName;
    }

    public String getStatus() {
        return status;
    }



    public void setIssueID(String issueID) {
        this.issueID = issueID;
    }



    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }



    public void setDaysToResolve(int daysToResolve) {
        this.daysToResolve = daysToResolve;
    }
}
