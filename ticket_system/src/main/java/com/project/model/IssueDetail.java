package com.project.model;

public class IssueDetail {

    private String issueTypeName;
    private String issueDescription;

    private String issueTypeID;
    private String issueStatusID;
    private String Priority;

    public String getIssueTypeID() {
        return issueTypeID;
    }
    public String getIssueStatusID() {
        return issueStatusID;
    }
    public String getPriority() {
        return Priority;
    }

    public String getIssueTypeName() {
        return issueTypeName;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

}
