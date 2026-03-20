package com.project.controllers;

import java.util.Date;
import com.project.service.IssueService;

public class SubmitIssue {

    // เพิ่ม throws Exception เพื่อส่งต่อ Error ไปให้หน้า UI จัดการ
      private IssueService issueService = new IssueService();

    public void submitIssue(String reporterName,
            String describe,
            String issueID,
            String eqID,
            String eqName,
            Date reportedDate,
            Date deadline) throws Exception {

        issueService.createIssue(
                reporterName,
                describe,
                issueID,
                eqID,
                eqName,
                reportedDate,
                deadline);
    }
}