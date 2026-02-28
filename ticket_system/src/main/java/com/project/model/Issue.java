package com.project.model;

import com.project.controllers.FetchIssueType;

import java.util.List;

public class Issue {
    private String IssueID;
    private String Type;
    private String issueDescription;
    private List<IssueDetail> AllIssue;
    

    public String getIssueID() {
        return IssueID;
    }

    public String getType() {
        return Type;
    }

    public String getissueDescription() {
        return issueDescription;
    }

    public List<IssueDetail> getAllIssue() {
        return AllIssue;
    }
}
