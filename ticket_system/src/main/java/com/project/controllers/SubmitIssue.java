package com.project.controllers;

import java.util.Date;
import com.project.service.IssueService;

public class SubmitIssue {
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