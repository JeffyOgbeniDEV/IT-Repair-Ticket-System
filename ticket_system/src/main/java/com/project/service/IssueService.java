package com.project.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.project.controllers.FetchMember;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.AddNewReport;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class IssueService {

    private static final double WEIGHT_SKILL_MATCH = 0.4;
    private static final double WEIGHT_LEVEL = 0.3;
    private static final double WEIGHT_WORKLOAD = 0.2;
    private static final double WEIGHT_SLA = 0.1;

    public static void createIssue(String reporterName, String describe, String issueID,
            String eqID, String eqName, Date reportedDate, Date deadline) throws Exception {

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
        List<Report> allReports = AddNewReport.getExistingReports();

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
        newReport.setReportID(generateNewReportId(allReports));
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

        AddNewReport.saveReportToHistory(newReport);
        saveMembersToJson(allMembers);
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

            double workloadPenalty = tech.getQueue() * 20.0;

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

    private static String generateNewReportId(List<Report> allReports) {
        if (allReports == null || allReports.isEmpty()) {
            return "1";
        }
        int maxId = 0;
        for (Report r : allReports) {
            try {
                int currentId = Integer.parseInt(r.getReportID());
                if (currentId > maxId) {
                    maxId = currentId;
                }
            } catch (NumberFormatException e) {
            }
        }
        return String.valueOf(maxId + 1);
    }
}