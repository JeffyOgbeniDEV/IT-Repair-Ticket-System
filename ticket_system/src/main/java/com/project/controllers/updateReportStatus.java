package com.project.controllers;

import com.project.model.Report;
import com.project.repository.JsonReportRepository;
import com.project.service.IssueService;

public class updateReportStatus {
    private IssueService issueService = new IssueService();

   public void updateReportStatus(Report h, String newStatus) throws Exception {
    h.setStatus(newStatus); // <--- ต้อง set ค่าใหม่ให้ Object ก่อน
    
    IssueService repo = new IssueService();
    repo.updateIssue(h);    // <--- แล้วค่อยโยนให้ Repository เซฟ
}
}
