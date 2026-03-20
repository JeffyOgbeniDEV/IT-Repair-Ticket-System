package com.project.view;

import com.project.controllers.PageController;
import com.project.controllers.updateReportStatus;
import com.project.controllers.CheckLogIn;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.FetchMember;
import com.project.repository.JsonReportRepository;

import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.HashMap;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TechnicianPage extends JPanel {

    private JTextField txtReportID;
    private JPanel listPanel;
    private PageController controller;

    private JsonReportRepository repo = new JsonReportRepository();

    CheckLogIn user = new CheckLogIn(null);
    // 1. ดึง ID ของช่างที่ล็อกอินอยู่
    String myTechID = user.getUserID();

    public TechnicianPage(PageController controller) {
        this.controller = controller;

        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(0, 0));

        // ===== TOP BAR (Search) =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        JLabel searchLabel = new JLabel("Report ID:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        searchLabel.setForeground(new Color(30, 30, 30));

        txtReportID = new JTextField(14);
        txtReportID.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtReportID.setPreferredSize(new Dimension(160, 32));
        txtReportID.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(2, 8, 2, 8)));

        JButton btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSearch.setBackground(new Color(30, 30, 30));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setPreferredSize(new Dimension(90, 32));
        btnSearch.setFocusPainted(false);
        btnSearch.setBorderPainted(false);
        btnSearch.setOpaque(true);

        JButton btnShowAll = new JButton("Show All");
        btnShowAll.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnShowAll.setBackground(new Color(30, 30, 30));
        btnShowAll.setForeground(Color.WHITE);
        btnShowAll.setPreferredSize(new Dimension(90, 32));
        btnShowAll.setFocusPainted(false);
        btnShowAll.setBorderPainted(false);
        btnShowAll.setOpaque(true);

        top.add(searchLabel);
        top.add(txtReportID);
        top.add(btnSearch);
        top.add(btnShowAll);

        add(top, BorderLayout.NORTH);

        // ===== CENTER (Card List) =====
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245, 245, 245));
        listPanel.setBorder(new EmptyBorder(12, 16, 12, 16));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(245, 245, 245));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchHistory());
        btnShowAll.addActionListener(e -> showAllHistory());
        showAllHistory();
    }

    // ================= Fetch techdata================//

    private FetchMember techData = new FetchMember();

    Members currentTech = techData.getMemberByID(myTechID);

    String techName = (currentTech != null && currentTech.getName() != null)
            ? currentTech.getName()
            : "Unknown Technician";

    // =================================================//
    // ===== CARD BUILDER =====

    private JPanel buildCard(Report h) {
        JPanel reportcard = new JPanel(new BorderLayout(0, 0));
        reportcard.setBackground(Color.WHITE);
        reportcard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        reportcard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

        JPanel LeftPanel = new JPanel();
        LeftPanel.setLayout(new BoxLayout(LeftPanel, BoxLayout.Y_AXIS));
        LeftPanel.setBackground(Color.WHITE);
        LeftPanel.setBorder(new EmptyBorder(0, 0, 0, 12));

        LeftPanel.add(infoRow("Report ID:", h.getReportID()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Equipment:", h.getEquipmentName()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Issue:", h.getIssueReported()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Technician:", techName));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Resolve Before:", String.valueOf(h.getDeadline())));

        reportcard.add(LeftPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setPreferredSize(new Dimension(300, 0));

        String status = h.getStatus() != null ? h.getStatus() : "";
        boolean resolved = status.equalsIgnoreCase("resolved") || status.equalsIgnoreCase("done");

        JLabel showStatus = new JLabel(status.isEmpty() ? "Pending" : status, SwingConstants.CENTER);
        showStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        showStatus.setForeground(Color.WHITE);
        showStatus.setOpaque(true);
        showStatus.setBackground(resolved ? new Color(39, 174, 96) : new Color(230, 126, 34));
        showStatus.setPreferredSize(new Dimension(100, 28));
        showStatus.setBorder(new EmptyBorder(4, 8, 4, 8));

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        topRight.setBackground(Color.WHITE);
        topRight.add(showStatus);

        JButton btnP = new JButton("In process");
        btnP.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnP.setBackground(new Color(241, 196, 15));
        btnP.setForeground(Color.BLACK);
        btnP.setPreferredSize(new Dimension(100, 30));
        btnP.setFocusPainted(false);
        btnP.setBorderPainted(false);
        btnP.setOpaque(true);
        /////////////////////////////////////////////
         btnP.addActionListener(e -> {
            updateReportStatus sts = new updateReportStatus();
            try {
                sts.updateReportStatus(h, "Inprocess ");
                System.out.println("Status was change to Inprocess State ID: " + h.getReportID());

                JOptionPane.showMessageDialog(null,
                        "Marked Job ID " + h.getReportID() + " as Inprocess!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                showAllHistory();
            } catch (Exception ex) {
                ex.printStackTrace();

                
                JOptionPane.showMessageDialog(null,
                        "Failed to update status: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }
        });
        /////////////////////////////////////////////

        JButton btnDone = new JButton("Resolved");
        btnDone.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDone.setBackground(new Color(39, 174, 96));
        btnDone.setForeground(Color.BLACK);
        btnDone.setPreferredSize(new Dimension(100, 30));
        btnDone.setFocusPainted(false);
        btnDone.setBorderPainted(false);
        btnDone.setOpaque(true);
        // btnDone.addActionListener(e -> change status);
        // ==================================================//
        btnDone.addActionListener(e -> {
            updateReportStatus sts = new updateReportStatus();
            try {
                sts.updateReportStatus(h, "Resolved");
                System.out.println("Status updated to Resolved for ID: " + h.getReportID());

                JOptionPane.showMessageDialog(null,
                        "Marked Job ID " + h.getReportID() + " as Resolved!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                showAllHistory();
            } catch (Exception ex) {
                ex.printStackTrace();

                
                JOptionPane.showMessageDialog(null,
                        "Failed to update status: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }
        });

        JPanel bottomRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        bottomRight.setBackground(Color.WHITE);
        bottomRight.add(btnP);
        bottomRight.add(btnDone);

        rightPanel.add(topRight, BorderLayout.NORTH);
        rightPanel.add(bottomRight, BorderLayout.SOUTH);

        reportcard.add(rightPanel, BorderLayout.EAST);

        return reportcard;
    }

    // ===== INFO ROW =====
    private JPanel infoRow(String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(110, 110, 110));
        lbl.setPreferredSize(new Dimension(82, 18));

        JLabel val = new JLabel(value != null ? value : "-");
        val.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        val.setForeground(new Color(30, 30, 30));

        row.add(lbl);
        row.add(val);
        return row;
    }

    // ===== SEARCH =====
    private void searchHistory() {
        String reportID = txtReportID.getText().trim();
        Report h = repo.findById(reportID);

        if (h != null) {
            listPanel.removeAll();
            listPanel.add(buildCard(h));
            listPanel.add(Box.createVerticalStrut(8));
            listPanel.revalidate();
            listPanel.repaint();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Report not found.",
                    "Not Found",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== SHOW ALL =====
    // By technichainID //
    public void showAllHistory() {
        listPanel.removeAll();

        // 2. โหลดข้อมูลช่างคนนี้ขึ้นมา เพื่อเอาค่า Priority จาก assignedReports
        List<Members> allMembers = FetchMember.getAllMembers();
        Members myProfile = allMembers.stream()
                .filter(m -> m.getMemberID().equals(myTechID))
                .findFirst()
                .orElse(null);

        // 3. สร้าง Map เก็บค่า Priority เอาไว้เทียบความสำคัญแบบไวๆ (ReportID ->
        // Priority)
        Map<String, Integer> priorityMap = new HashMap<>();
        if (myProfile != null && myProfile.getAssignedReports() != null) {
            for (Members.AssignedReport ar : myProfile.getAssignedReports()) {
                priorityMap.put(String.valueOf(ar.getReportID()), ar.getPriority());
            }
        }

        // 4. ดึง Report, กรองเฉพาะงานตัวเอง, และเริ่มจัดเรียง (Sort)
        List<Report> myQueue = repo.getAll().stream()
                // กรองเฉพาะงานของฉัน
                .filter(r -> myTechID.equals(r.getTechnicianID()))
                // (ทางเลือก) ซ่อนงานที่ทำเสร็จแล้ว
                .filter(r -> !"Resolved".equalsIgnoreCase(r.getStatus()) && !"Done".equalsIgnoreCase(r.getStatus()))
                // จัดเรียงคิวแบบ 2 ชั้น (Priority -> Deadline)
                .sorted((r1, r2) -> {
                    // ดึงค่า Priority ออกมาจาก Map (ถ้าหาไม่เจอให้เป็น 0 ไว้ก่อน)
                    int p1 = priorityMap.getOrDefault(r1.getReportID(), 0);
                    int p2 = priorityMap.getOrDefault(r2.getReportID(), 0);

                    // เงื่อนไขที่ 1: Priority ไม่เท่ากัน ให้เอาตัวที่ Priority มากกว่าขึ้นก่อน
                    // (เรียงจากมากไปน้อย)
                    if (p1 != p2) {
                        return Integer.compare(p2, p1);
                    }

                    // เงื่อนไขที่ 2: ถ้า Priority เท่ากัน ให้เอาตัวที่ DaysToResolve (หรือ
                    // Deadline) น้อยกว่าขึ้นก่อน (ใกล้ถึงวันกำหนด)
                    return Integer.compare(r1.getDaysToResolve(), r2.getDaysToResolve());
                })
                .collect(Collectors.toList());

        // 5. วาดการ์ดลง GUI
        for (Report h : myQueue) {
            listPanel.add(buildCard(h));
            listPanel.add(Box.createVerticalStrut(8));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ===== REFRESH =====
    public void refreshTable() {
        showAllHistory();
    }
}