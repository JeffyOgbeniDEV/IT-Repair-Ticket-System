package com.project.model;

import com.project.controllers.FetchHistory;

    public class History {
        private String reportID;
        private String issueReported;
        private String equipmentName;

        // getter
        public String getReportID()
        {
            return reportID;
        }

        public String getIssueReported() {
            return issueReported;
        }

        public String getEquipmentName() {
            return equipmentName;
        }
    }
