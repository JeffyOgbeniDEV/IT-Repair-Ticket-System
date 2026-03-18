package com.project.controllers;

import java.util.Date;
import com.project.service.IssueService;

public class SubmitIssue {

    // เพิ่ม throws Exception เพื่อส่งต่อ Error ไปให้หน้า UI จัดการ (เช่น เด้ง Popup
    // เตือน)
    public static void submitIssue(String reporterName,
            String describe,
            String issueID,
            String eqID,
            String eqName,
            Date reportedDate,
            Date deadline) throws Exception {

        // ส่งข้อมูลทั้งหมดไปให้ IssueService ทำงานต่อ
        IssueService.createIssue(
                reporterName,
                describe,
                issueID,
                eqID,
                eqName,
                reportedDate,
                deadline);
    }
}