package com.project.controllers;

import com.project.model.Report;
import com.project.model.Members;
import com.project.repository.JsonReportRepository;
import com.project.repository.FetchMember;
import com.project.service.IssueService;

public class UpdateReportStatus {
    private IssueService repo = new IssueService();
    private FetchMember members = new FetchMember();

    public void updateReportStatus(Report h, String newStatus, String mytechID) throws Exception {

        Members tech = members.getMemberByID(mytechID);
        if (tech != null) {

            if ("Resolved".equalsIgnoreCase(newStatus)) {

                if (tech.getQueue() > 0) {
                    tech.setQueue(tech.getQueue() - 1);
                }
                
            } else if ("Inprocess".equalsIgnoreCase(newStatus)) {
                
                tech.setQueue(tech.getQueue() + 1);
            }

            members.updateMember(tech);
            
        }
        h.setStatus(newStatus); 
        repo.updateIssue(h);
    }
}
