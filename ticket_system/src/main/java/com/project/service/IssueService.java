package com.project.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.JsonReportRepository;
import com.project.repository.FetchMember;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class IssueService {

    private static final double BEGINNER_TRAINING_BONUS = 10.0;
    // ===========Set weight score=====================//
    private static final double WEIGHT_SKILL_MATCH = 0.4;
    private static final double WEIGHT_LEVEL = 0.3;
    private static final double WEIGHT_WORKLOAD = 0.2;
    private static final double WEIGHT_SLA = 0.1;

    private JsonReportRepository repo = new JsonReportRepository();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    // ============create==============================//
    public void createIssue(String reporterName, String describe, String issueID,
            String eqID, String eqName, Date reportedDate, Date deadline) throws Exception {

        // check null
        validateInput(reporterName, describe, issueID, eqID, eqName, reportedDate, deadline);

        long diffInMillies = Math.abs(deadline.getTime() - reportedDate.getTime());
        int daysToResolve = (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS); // ms --> n days

        if (deadline.before(reportedDate)) {
            throw new Exception("Deadline cannot be before reported date.");
        }

        String impact = getImpactFromIssueID(issueID);
        int basePriority = calculateBasePriority(impact, daysToResolve);

        List<Members> allMembers = FetchMember.getAllMembers();

        // find technicians
        List<Members> technicians = allMembers.stream()
                .filter(m -> "TECHNICIAN".equalsIgnoreCase(m.getRole()))
                .collect(Collectors.toList()); // list : specific role

        if (technicians.isEmpty()) {
            throw new Exception("Error: No technicians available in the system.");
        }

        // check report skill
        String requiredSkill = determineRequiredSkill(issueID);
        // find match technician
        Members bestTechnician = assignTechnician(technicians, requiredSkill, basePriority, daysToResolve);

        if (bestTechnician == null) {
            throw new Exception("Error: Could not assign a technician.");
        }

        // set new report
        Report newReport = new Report();
        newReport.setReportID(repo.generateNewId());
        newReport.setEquipmentID(eqID);
        newReport.setEquipmentName(eqName);
        newReport.setIssueReported(describe);
        newReport.setIssueID(issueID);
        newReport.setReportedDate(sdf.format(reportedDate));
        newReport.setDeadline(sdf.format(deadline));
        newReport.setDaysToResolve(daysToResolve);
        newReport.setTechnicianID(bestTechnician.getMemberID());
        newReport.setReporterName(reporterName);
        newReport.setStatus("Inprocess");

        bestTechnician.setQueue(bestTechnician.getQueue() + 1);
        // ถ้ายังไม่มี value assign report สร้าง key: value ใหม่
        if (bestTechnician.getAssignedReports() == null) {
            bestTechnician.setAssignedReports(new java.util.ArrayList<Members.AssignedReport>());
        }

        bestTechnician.getAssignedReports().add(
                new Members.AssignedReport(Integer.parseInt(newReport.getReportID()), basePriority));

        repo.save(newReport);
        saveMembersToJson(allMembers);
    }

    // ===================calculate impact=================================//
    private int getImpactScore(String impact) {
        if (impact == null)
            return 1;
        switch (impact.toUpperCase()) {
            case "HIGH":
                return 3;
            case "MEDIUM":
                return 2;
            case "LOW":
                return 1;
            default:
                return 1;
        }
    }

    private String getImpactFromIssueID(String issueID) {
        if ("2-2".equals(issueID)) // serverdown most impact
            return "HIGH";
        if (issueID != null && issueID.startsWith("2-"))
            return "MEDIUM";
        return "LOW";
    }

    // ============ impact form day to resolve =================
    private int calculateBasePriority(String impact, int daysToResolve) {
        int score = getImpactScore(impact);
        if (daysToResolve <= 1)
            score += 2;
        else if (daysToResolve <= 3)
            score += 1;
        return Math.min(score, 5); // less than 5
    }

    private String determineRequiredSkill(String issueID) {
        if (issueID == null)
            return "Hardware Repair";
        if (issueID.startsWith("1-"))
            return "Hardware Repair";
        if (issueID.startsWith("2-"))
            return "Network";
        if (issueID.startsWith("3-"))
            return "Electrical";
        return "Hardware Repair";
    }

    // ======================== assign new reports in tech
    // ==========================//
    private Members assignTechnician(List<Members> technicians, String requiredSkill, int priority, int daysToResolve) {

        Members bestTech = null;
        double highestScore = Double.NEGATIVE_INFINITY;
        double slaScore = Math.max(0, 10 - daysToResolve) * 10;

        for (Members tech : technicians) {
            double skillMatchScore = (tech.getSkill() != null && tech.getSkill().equalsIgnoreCase(requiredSkill))
                    ? 100.0
                    : 0.0;

            double levelScore = 0.0;
            if (tech.getLevel() != null) {
                switch (tech.getLevel().toLowerCase()) {
                    case "expert":
                        levelScore = 100.0;
                        break;
                    case "intermediate":
                        levelScore = 60.0;
                        break;
                    case "beginner":
                        levelScore = 30.0;
                        break;
                }
            }

            int currentWorkload = priority + tech.getQueue();
            if (tech.getAssignedReports() != null) {
                for (Members.AssignedReport ar : tech.getAssignedReports()) {
                    currentWorkload += ar.getPriority();
                }
            }
            double workloadPenalty = currentWorkload * 5.0;

            double totalScore = (skillMatchScore * WEIGHT_SKILL_MATCH) +
                    (levelScore * WEIGHT_LEVEL) -
                    (workloadPenalty * WEIGHT_WORKLOAD) +
                    (slaScore * WEIGHT_SLA);

            if (priority >= 4)
                totalScore += (levelScore * 0.2);

            if (priority <= 2 && tech.getLevel() != null &&
                    tech.getLevel().equalsIgnoreCase("beginner")) {
                totalScore += BEGINNER_TRAINING_BONUS;
            }

            if (totalScore > highestScore) {
                highestScore = totalScore;
                bestTech = tech;
            }
        }
        return bestTech;
    }

    // --- ปรับปรุง Method อื่นๆ ให้ Clean ขึ้น ---

    public void updateIssue(Report updatedReport) {
        List<Report> reports = repo.getAll();
        List<Members> members = FetchMember.getAllMembers();
        boolean isMemberUpdated = false;

        for (int i = 0; i < reports.size(); i++) {
            Report oldReport = reports.get(i);

            if (oldReport.getReportID().equals(updatedReport.getReportID())) {

                // กรณีที่ 1: เปลี่ยนประเภทปัญหา (IssueID เปลี่ยน) -> Auto Reassign
                // ช่างใหม่ให้ตรงสาย
                if (!oldReport.getIssueID().equals(updatedReport.getIssueID())) {
                    reassignTechnician(updatedReport); // เมธอดนี้มีการสั่งเซฟข้อมูลข้างในแล้ว
                    return;
                }
                // กรณีที่ 2: Issue เหมือนเดิม แต่มีการ "เปลี่ยนช่าง" (Manual Assign)
                else if (oldReport.getTechnicianID() != null
                        && !oldReport.getTechnicianID().equals(updatedReport.getTechnicianID())) {

                    // 2.1 ลบงานและลดคิวของ "ช่างคนเก่า"
                    for (Members m : members) {
                        if (m.getMemberID().equals(oldReport.getTechnicianID())) {
                            if (m.getAssignedReports() != null) {
                                m.getAssignedReports().removeIf(
                                        ar -> String.valueOf(ar.getReportID()).equals(updatedReport.getReportID()));
                            }
                            m.setQueue(Math.max(0, m.getQueue() - 1));
                            break;
                        }
                    }

                    // 2.2 เพิ่มงานและคิวให้ "ช่างคนใหม่"
                    for (Members m : members) {
                        if (m.getMemberID().equals(updatedReport.getTechnicianID())) {
                            m.setQueue(m.getQueue() + 1);
                            if (m.getAssignedReports() == null) {
                                m.setAssignedReports(new java.util.ArrayList<>());
                            }
                            // ใส่ Priority ของงาน (ในที่นี้ตั้ง Default ไว้ที่ 3
                            // หรือคุณสามารถเขียนสูตรดึงค่า Priority มาใส่ใหม่ได้)
                            m.getAssignedReports()
                                    .add(new Members.AssignedReport(Integer.parseInt(updatedReport.getReportID()), 3));
                            break;
                        }
                    }
                    isMemberUpdated = true;
                }

                // อัปเดตข้อมูลลงในลิสต์ Report
                reports.set(i, updatedReport);
                break;
            }
        }

        // เซฟไฟล์ Report ทับเสมอ
        repo.saveAll(reports);

        // ถ้ามีการแก้ไขช่าง ให้เซฟไฟล์ Members ด้วย
        if (isMemberUpdated) {
            saveMembersToJson(members);
        }
    }

    public void reassignTechnician(Report report) {
        List<Members> members = FetchMember.getAllMembers();
        List<Report> reports = repo.getAll();

        // 1. จัดการ "ช่างคนเก่า"
        String oldTechnicianID = report.getTechnicianID();
        if (oldTechnicianID != null && !oldTechnicianID.trim().isEmpty()) {
            for (Members m : members) {
                if (m.getMemberID().equals(oldTechnicianID)) {
                    // ลบงานออกจากลิสต์
                    if (m.getAssignedReports() != null) {
                        m.getAssignedReports()
                                .removeIf(ar -> String.valueOf(ar.getReportID()).equals(report.getReportID()));
                    }
                    // ลดคิว
                    m.setQueue(Math.max(0, m.getQueue() - 1));
                    break; // เจอแล้ว หยุดหา
                }
            }
        }

        // 2. หา "ช่างคนใหม่"
        String requiredSkill = determineRequiredSkill(report.getIssueID());
        List<Members> technicians = members.stream()
                .filter(m -> "TECHNICIAN".equalsIgnoreCase(m.getRole()))
                .collect(Collectors.toList());

        // คำนวณ Priority ใหม่ เผื่อว่าวันเวลาเปลี่ยน (ถ้าใน Report มีเก็บ Priority ไว้
        // ควรใช้ค่านั้น แต่ถ้าไม่มีก็คำนวณใหม่)
        int priority = calculateBasePriority(getImpactFromIssueID(report.getIssueID()), report.getDaysToResolve());

        Members bestNewTech = assignTechnician(technicians, requiredSkill, priority, report.getDaysToResolve());

        if (bestNewTech != null) {
            // 3. อัปเดตข้อมูลช่างคนใหม่และ Report
            report.setTechnicianID(bestNewTech.getMemberID()); // เปลี่ยนช่างใน Report
            bestNewTech.setQueue(bestNewTech.getQueue() + 1); // เพิ่มคิว

            if (bestNewTech.getAssignedReports() == null) {
                bestNewTech.setAssignedReports(new java.util.ArrayList<Members.AssignedReport>());
            }
            bestNewTech.getAssignedReports()
                    .add(new Members.AssignedReport(Integer.parseInt(report.getReportID()), priority));

            // 4. แก้ไข Report ในลิสต์กลางก่อน Save
            for (int i = 0; i < reports.size(); i++) {
                if (reports.get(i).getReportID().equals(report.getReportID())) {
                    reports.set(i, report);
                    break;
                }
            }

            // 5. บันทึกลงไฟล์
            repo.saveAll(reports);
            saveMembersToJson(members);
        } else {
            System.err.println("Warning: Cannot find new technician for reassigning report ID " + report.getReportID());
        }
    }

    // =====================check null?=============================
    private void validateInput(String reporterName, String describe, String issueID, String eqID,
            String eqName, Date reportedDate, Date deadline) throws Exception {
        if (reporterName == null || reporterName.trim().isEmpty() ||
                describe == null || describe.trim().isEmpty() ||
                issueID == null || issueID.trim().isEmpty() ||
                eqID == null || eqID.trim().isEmpty() ||
                eqName == null || eqName.trim().isEmpty() ||
                reportedDate == null || deadline == null) {
            throw new Exception("Please fill all data fields correctly.");
        }
    }

    private void saveMembersToJson(List<Members> members) {
        String filePath = System.getProperty("user.dir") + "/ticket_system/src/main/resources/data/members.json";
        File file = new File(filePath);

        // สร้างโฟลเดอร์ทั้งหมดตาม Path ถ้ามันยังไม่มีอยู่
        file.getParentFile().mkdirs();

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(file)) {
            gson.toJson(members, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /// ===================== Delete ===========================//
    public void deleteIssue(String reportID) {

        List<Report> reports = repo.getAll();

        List<Members> members = FetchMember.getAllMembers();

        if (reports == null || reports.isEmpty())

            return;

        Report target = null;

        // หา report ที่จะลบ

        for (Report r : reports) {

            if (r.getReportID().equals(reportID)) {

                target = r;

                break;

            }

        }

        if (target == null)

            return;

        String technicianID = target.getTechnicianID();

        // update technician

        for (Members m : members) {

            if (m.getMemberID().equals(technicianID)) {

                // ลบ report ออกจาก assignedReports

                m.getAssignedReports().removeIf(ar -> String.valueOf(ar.getReportID()).equals(reportID));

                // ลด queue

                m.setQueue(Math.max(0, m.getQueue() - 1));

                break;

            }

        }

        // ลบ report

        reports.removeIf(r -> r.getReportID().equals(reportID));

        repo.saveAll(reports);

        saveMembersToJson(members);

    }
}