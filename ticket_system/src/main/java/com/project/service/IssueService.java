package com.project.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.JsonReportRepository;
import com.project.repository.FetchMember;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class IssueService {

    //========================Set weight  =========================
    private static final double WEIGHT_SKILL_MATCH = 0.4;
    private static final double WEIGHT_LEVEL = 0.3;
    private static final double WEIGHT_WORKLOAD = 0.2;
    private static final double WEIGHT_SLA = 0.1;

    //=============================================================

    JsonReportRepository repo = new JsonReportRepository();

    public void createIssue(String reporterName, String describe, String issueID,
            String eqID, String eqName, Date reportedDate, Date deadline) throws Exception {

        /// check field
        if (reporterName == null || reporterName.trim().isEmpty() ||
                describe == null || describe.trim().isEmpty() ||
                issueID == null || issueID.trim().isEmpty() ||
                eqID == null || eqID.trim().isEmpty() ||
                eqName == null || eqName.trim().isEmpty() ||
                reportedDate == null || deadline == null) {
            throw new Exception("Please fill all data");
        }

        long reportedTime = reportedDate.getTime() / (24 * 60 * 60 * 1000);
        long deadlineTime = deadline.getTime() / (24 * 60 * 60 * 1000);

        if (deadlineTime < reportedTime) {
            throw new Exception(" Deadline is not less than Currentime");
        }

        List<Members> allMembers = FetchMember.getAllMembers();
        List<Report> allReports = repo.getAll();

        long diffInMillies = Math.abs(deadline.getTime() - reportedDate.getTime());
        int daysToResolve = (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        int basePriority = calculateBasePriority(issueID, daysToResolve);

        List<Members> technicians = allMembers.stream()
                .filter(m -> "Technician".equalsIgnoreCase(m.getRole()))
                .collect(Collectors.toList());

        if (technicians.isEmpty()) {
            throw new Exception("Error: No technicians available in the system.");
        }

        String requiredSkill = determineRequiredSkill(issueID);
        Members bestTechnician = assignTechnician(technicians, requiredSkill, basePriority, daysToResolve);

        if (bestTechnician == null) {
            throw new Exception("Error: Could not assign a technician.");
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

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
        newReport.setStatus("In process");

        bestTechnician.setQueue(bestTechnician.getQueue() + 1);

        bestTechnician.getAssignedReports().add(
                new Members.AssignedReport(Integer.parseInt(newReport.getReportID()), basePriority));

        repo.save(newReport);
        saveMembersToJson(allMembers);
    }

    private static int calculateQueueScore(Members tech) {
        if (tech.getAssignedReports() == null)
            return 0;

        return tech.getAssignedReports()
                .stream()
                .mapToInt(ar -> ar.getPriority())
                .sum();
    }

    private static Members assignTechnician(List<Members> technicians, String requiredSkill,
            int priority, int daysToResolve) {
        Members bestTech = null;
        double highestScore = Double.NEGATIVE_INFINITY;

        double slaScore = Math.max(0, 10 - daysToResolve) * 10;

        for (Members tech : technicians) {
            double skillMatchScore = tech.getSkill() != null && tech.getSkill().equalsIgnoreCase(requiredSkill) ? 100.0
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

            int queueScore = calculateQueueScore(tech);
            double workloadPenalty = queueScore * 5.0;

            double totalScore = (skillMatchScore * WEIGHT_SKILL_MATCH) +
                    (levelScore * WEIGHT_LEVEL) -
                    (workloadPenalty * WEIGHT_WORKLOAD) +
                    (slaScore * WEIGHT_SLA);

            if (priority >= 4) {
                totalScore += (levelScore * 0.2);
            }

            if (totalScore > highestScore) {
                highestScore = totalScore;
                bestTech = tech;
            }
        }

        return bestTech;
    }

    private static int calculateBasePriority(String issueID, int daysToResolve) {
        int priority = 1;

        if (issueID != null) {
            if (issueID.startsWith("1-"))
                priority += 2;
            if (issueID.startsWith("2-"))
                priority += 1;
            if (issueID.startsWith("3-"))
                priority += 0;
        }

        if (daysToResolve <= 1)
            priority += 2;
        else if (daysToResolve <= 3)
            priority += 1;

        return Math.min(priority, 5);
    }

    private static String determineRequiredSkill(String issueID) {
        if (issueID != null) {
            if (issueID.startsWith("1-"))
                return "Electrical";
            if (issueID.startsWith("2-"))
                return "Software";
        }
        return "Mechanical";
    }

    private static void saveMembersToJson(List<Members> members) {

        String baseDir = System.getProperty("user.dir");

        if (!baseDir.endsWith("ticket_system")) {
            baseDir = baseDir + "/ticket_system";
        }

        String filePath = baseDir + "/src/main/resources/data/members.json";

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(members, writer);
            System.out.println("Success update members.json!");
        } catch (IOException e) {
            System.err.println("Error saving members.json: " + e.getMessage());
        }
    }

    public void reassignTechnician(Report h) {

        List<Members> members = FetchMember.getAllMembers();
        List<Report> reports = repo.getAll();

        Report target = null;

        for (Report r : reports) {
            if (r.getReportID().equals(h.getReportID())) {
                target = r;
                break;
            }
        }

        if (target == null)
            return;

        String oldTechID = target.getTechnicianID();

        for (Members m : members) {
            if (m.getMemberID().equals(oldTechID)) {

                m.getAssignedReports().removeIf(ar -> String.valueOf(ar.getReportID()).equals(h.getReportID()));

                m.setQueue(Math.max(0, m.getQueue() - 1));
                break;
            }
        }

        int days = h.getDaysToResolve();
        int priority = calculateBasePriority(h.getIssueID(), days);
        String requiredSkill = determineRequiredSkill(h.getIssueID());

        List<Members> technicians = members.stream()
                .filter(m -> "Technician".equalsIgnoreCase(m.getRole()))
                .toList();

        Members best = assignTechnician(technicians, requiredSkill, priority, days);

        if (best == null)
            return;

        best.setQueue(best.getQueue() + 1);
        best.getAssignedReports().add(
                new Members.AssignedReport(
                        Integer.parseInt(h.getReportID()),
                        priority));

        target.setTechnicianID(best.getMemberID());

        saveMembersToJson(members);
        repo.saveAll(reports);
    }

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

    public void updateIssue(Report h) {
        List<Report> reports = repo.getAll();
        boolean found = false;

        for (int i = 0; i < reports.size(); i++) {
            if (reports.get(i).getReportID().equals(h.getReportID())) {
                Report old = reports.get(i);
                String oldIssueID = old.getIssueID();

                // อัปเดตค่าต่างๆ จาก h (ตัวที่ส่งมาจาก UI) ลงใน old (ตัวที่อยู่ใน List)
                old.setIssueID(h.getIssueID());
                old.setDeadline(h.getDeadline());
                old.setEquipmentName(h.getEquipmentName()); // เพิ่มเติมเผื่อมีการแก้ไขชื่ออุปกรณ์
                old.setIssueReported(h.getIssueReported());
                old.setEquipmentID(h.getEquipmentID());
                old.setStatus(h.getStatus());// อัปเดตรายละเอียดปัญหา

                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date deadline = sdf.parse(h.getDeadline());
                    Date reported = sdf.parse(old.getReportedDate());
                    long diff = Math.abs(deadline.getTime() - reported.getTime());
                    int days = (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                    old.setDaysToResolve(days);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // ตรวจสอบว่าถ้า IssueID เปลี่ยน ต้องคำนวณช่างใหม่ (Reassign)
                if (!oldIssueID.equals(h.getIssueID())) {
                    reassignTechnician(old);
                    // หมายเหตุ: ใน reassignTechnician มีการ saveAll อยู่แล้ว
                    // แต่ควรย้ายมา save ทีเดียวที่ท้าย method นี้
                }

                found = true;
                break;
            }
        }

        if (found) {
            repo.saveAll(reports);
            System.out.println("Updated successfully: " + h.getReportID());
        }
    }

    public void changeStatus(Report report, String newStatus) throws Exception {
        IssueService newState = new IssueService();
        Report reports = new Report();
        reports.setStatus(newStatus);
        newState.updateIssue(report);
    }

}