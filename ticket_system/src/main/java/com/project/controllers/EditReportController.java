package com.project.controllers;

import com.project.model.Report;
import com.project.service.IssueService;
import java.util.Date;

public class EditReportController {

    private IssueService service = new IssueService();

    public void updateIssue(Report report,
                            String equipmentName,
                            String equipmentID,
                            String issueDetail,
                            String issueID,
                            Date deadline) throws Exception {

        // validation ระดับ controller

        if(equipmentName == null || equipmentName.trim().isEmpty()) {
            throw new Exception("Equipment Name cannot be empty.");
        }

        if(equipmentID == null || equipmentID.trim().isEmpty()) {
            throw new Exception("Equipment ID cannot be empty.");
        }

        if(issueDetail == null || issueDetail.trim().isEmpty()) {
            throw new Exception("Issue Detail cannot be empty.");
        }

        if(issueID == null || issueID.trim().isEmpty()) {
            throw new Exception("Issue ID cannot be empty.");
        }

        if(deadline == null) {
            throw new Exception("Deadline cannot be null.");
        }


        if(deadline.before(new Date())){
            throw new Exception("Deadline cannot be in the past.");
        }

        // update model
        report.setEquipmentName(equipmentName);
        report.setEquipmentID(equipmentID);
        report.setIssueReported(issueDetail);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        report.setDeadline(sdf.format(deadline));
        report.setIssueID(issueID);

        // เรียก service
        service.updateIssue(report);
    }

    public void deleteIssue(String reportID){
        service.deleteIssue(reportID);
    }
}