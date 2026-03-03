package com.project.model;

import com.project.controllers.FetchHistory;

    public class History {
        private String reportID;
        private String eQuipmentID;
        private String equipmentName;
        private String issueReported;
        private String issueID;
        private String reportedDate;
        private String deadline;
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

        public String getDeadline() {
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
    }
