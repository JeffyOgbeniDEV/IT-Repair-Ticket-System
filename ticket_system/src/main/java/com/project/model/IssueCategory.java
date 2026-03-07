package com.project.model;

import java.util.List;

public class IssueCategory {

    private String issueCategoryID;
    private String type;
    private List<IssueType> issueTypes;

    // Getters
    public String getIssueCategoryID() {
        return issueCategoryID;
    }

    public String getType() {
        return type;
    }

    public List<IssueType> getIssueTypes() {
        return issueTypes;
    }

}
