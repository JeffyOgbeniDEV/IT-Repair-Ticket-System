package com.project.view;

import com.project.controllers.PageController;
import com.project.controllers.updateReportStatus;
import com.project.controllers.CheckLogIn;
import com.project.model.IssueCategory;
import com.project.model.IssueType;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.FetchIssueType;
import com.project.repository.JsonReportRepository;

import java.util.List;
import java.util.Map;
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

    // field
    private Members currentUser;
    private String myTechID;
    private String techName;
    private Map<String, Integer> priorityMap = new HashMap<>();
    private updateReportStatus statusService = new updateReportStatus();

    public TechnicianPage(PageController controller) {
        this.controller = controller;

        currentUser = CheckLogIn.getCurrentUser();

        if (currentUser == null) {
            JOptionPane.showMessageDialog(null, "Please login first!");
            controller.showLoginPage();

        }

        myTechID = currentUser.getMemberID();
        techName = currentUser.getName();

        if (currentUser.getAssignedReports() != null) {
            for (Members.AssignedReport ar : currentUser.getAssignedReports()) {
                priorityMap.put(String.valueOf(ar.getReportID()), ar.getPriority());
            }
        }

        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(0, 0));

        // ===== TOP BAR (Search) =====
        JPanel top = new JPanel(new GridBagLayout());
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

        JPanel topl = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        topl.setBackground(Color.WHITE);
        JPanel topr = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        topr.setBackground(Color.WHITE);

        JButton btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSearch.setBackground(new Color(30, 30, 30));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setPreferredSize(new Dimension(90, 32));
        btnSearch.setFocusPainted(false);
        btnSearch.setBorderPainted(false);
        btnSearch.setOpaque(true);
        btnSearch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        txtReportID.addActionListener(e -> btnSearch.doClick());

        JButton btnShowAll = new JButton("Show All");
        btnShowAll.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnShowAll.setBackground(new Color(30, 30, 30));
        btnShowAll.setForeground(Color.WHITE);
        btnShowAll.setPreferredSize(new Dimension(90, 32));
        btnShowAll.setFocusPainted(false);
        btnShowAll.setBorderPainted(false);
        btnShowAll.setOpaque(true);
        btnShowAll.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        topl.add(searchLabel);
        topl.add(txtReportID);
        topl.add(btnSearch);
        topl.add(btnShowAll);

        /// ===============Add Show resolved=============//////
        JButton btnShowResolved = new JButton("Show Resolved");
        btnShowResolved.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnShowResolved.setBackground(new Color(39, 174, 96)); // สีเขียว
        btnShowResolved.setForeground(Color.WHITE);
        btnShowResolved.setPreferredSize(new Dimension(130, 32));
        btnShowResolved.setFocusPainted(false);
        btnShowResolved.setBorderPainted(false);
        btnShowResolved.setOpaque(true);
        btnShowResolved.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        topl.add(btnShowResolved);
        btnShowResolved.addActionListener(e -> showResolvedHistory());

        // ===============================================/////////
        topr.add(controller.getProfile());

        GridBagConstraints left = new GridBagConstraints();
        left.weightx = 0.7;
        left.fill = GridBagConstraints.HORIZONTAL;
        left.anchor = GridBagConstraints.WEST;
        top.add(topl, left);

        GridBagConstraints right = new GridBagConstraints();
        right.weightx = 0.3;
        right.fill = GridBagConstraints.HORIZONTAL;
        right.anchor = GridBagConstraints.EAST;
        top.add(topr, right);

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

    // ===== CARD BUILDER =====

    private JPanel buildCard(Report h, boolean showbtn) {
        JPanel reportcard = new JPanel(new BorderLayout(0, 0));
        reportcard.setBackground(Color.WHITE);
        reportcard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        reportcard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));

        JPanel LeftPanel = new JPanel();
        LeftPanel.setLayout(new BoxLayout(LeftPanel, BoxLayout.Y_AXIS));
        LeftPanel.setBackground(Color.WHITE);
        LeftPanel.setBorder(new EmptyBorder(0, 0, 0, 12));
        
         //========================= Add collor for Date field
        int days = h.getDaysToResolve();
         Color dayColor = new Color(0,0,0) ;
        if(h.getStatus().equals("Inprocess")){
            dayColor = (days <= 2) ? Color.RED 
               : (days <= 5) ? new Color(204, 153, 0) 
               : new Color(0, 153, 0);
        }
        

        LeftPanel.add(infoRow("Resolve Before:", String.valueOf(h.getDeadline()), dayColor));
        LeftPanel.add(infoRow("Days to Resolve:", String.valueOf(days), dayColor));

        //=========================
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Reported Date:", h.getReportedDate()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Report ID:", h.getReportID()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Equipment ID:", h.getEquipmentID()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Equipment:", h.getEquipmentName()));
        LeftPanel.add(Box.createVerticalStrut(4));

        String issueID = h.getIssueID();
        String issueTypeName = "", type = "";

        List<IssueCategory> allIssueType = FetchIssueType.getIssueTypes();

        outerLoop: for (int i = 0; i < allIssueType.size(); i++) {

            List<IssueType> details = allIssueType.get(i).getIssueTypes();

            for (int j = 0; j < details.size(); j++) {
                if (details.get(j).getIssueTypeID().equals(issueID)) {

                    type = allIssueType.get(i).getType();
                    issueTypeName = details.get(j).getIssueTypeName();
                    break outerLoop;

                }
            }
        }

        LeftPanel.add(infoRow("Issue ID:", issueID + " : " + type + " " + issueTypeName));

        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Issue:", h.getIssueReported()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Reporter:", h.getReporterName()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Technician:", techName));
        LeftPanel.add(Box.createVerticalStrut(4));

       

        LeftPanel.add(Box.createVerticalStrut(4));

        reportcard.add(LeftPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setPreferredSize(new Dimension(300, 0));

        String status = h.getStatus() != null ? h.getStatus() : "";
        boolean resolved = status.equalsIgnoreCase("resolved");
        boolean inProcess = status.equalsIgnoreCase("inprocess");
        boolean onHold = status.equalsIgnoreCase("on hold");


        JLabel lblStatus = new JLabel(status.isEmpty() ? "Pending" : status, SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblStatus.setForeground(onHold ? Color.BLACK : Color.WHITE);
        lblStatus.setOpaque(true);
        lblStatus.setBackground(resolved ? new Color(39, 174, 96) : inProcess ? new Color(230, 126, 34): new Color(241, 196, 15));
        lblStatus.setPreferredSize(new Dimension(100, 28));
        lblStatus.setBorder(new EmptyBorder(4, 8, 4, 8));

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        topRight.setBackground(Color.WHITE);
        topRight.add(lblStatus);

        JButton btnP = new JButton("In process");
        btnP.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnP.setBackground(new Color(241, 196, 15));
        btnP.setForeground(Color.BLACK);
        btnP.setPreferredSize(new Dimension(100, 30));
        btnP.setFocusPainted(false);
        btnP.setBorderPainted(false);
        btnP.setOpaque(true);
        btnP.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        /////////////////////////////////////////////
        btnP.addActionListener(e -> {
            try {
                if(h.getStatus().equalsIgnoreCase("Inprocess")){
                    JOptionPane.showMessageDialog(null,
                            "This job is already in process.",
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                else{
                int confirmI = JOptionPane.showConfirmDialog(
                        null,
                        "Change Status?",
                        "Status",
                        JOptionPane.OK_CANCEL_OPTION);

                if (confirmI == JOptionPane.OK_OPTION) {
                    statusService.updateReportStatus(h, "Inprocess",myTechID);

                    System.out.println("Status was change to Inprocess State ID: " + h.getReportID());

                    JOptionPane.showMessageDialog(null,
                            "Marked Job ID " + h.getReportID() + " as Inprocess!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    showAllHistory();
                }
            }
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
        btnDone.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // btnDone.addActionListener(e -> change status);
        // ==================================================//
        btnDone.addActionListener(e -> {
            try {
                int confirmR = JOptionPane.showConfirmDialog(
                        null,
                        "Change Status?",
                        "Status",
                        JOptionPane.OK_CANCEL_OPTION);

                if (confirmR == JOptionPane.OK_OPTION) {
                    statusService.updateReportStatus(h, "Resolved",myTechID);

                    System.out.println("Status was change to Resolved State ID: " + h.getReportID());

                    JOptionPane.showMessageDialog(null,
                            "Marked Job ID " + h.getReportID() + " as Resolved!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    showAllHistory();
                }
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

        //////////////////////
        if (showbtn) {
            bottomRight.add(btnDone);
        }else{
            bottomRight.add(btnP);
        }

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
        lbl.setPreferredSize(new Dimension(95, 18));

        JLabel val = new JLabel(value != null ? value : "-");
        val.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        val.setForeground(new Color(30, 30, 30));

        row.add(lbl);
        row.add(val);
        return row;
    }

    //====================== for deadline ================
    // เมธอด infoRow แบบพิเศษสำหรับเปลี่ยนสีตัวเลข (รับ Color เพิ่มมา 1 ตัว)
    private JPanel infoRow(String label, String value, Color valueColor) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(110, 110, 110));
        lbl.setPreferredSize(new Dimension(95, 18));

        JLabel val = new JLabel(value != null ? value : "-");
        val.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        val.setForeground(valueColor); 

        row.add(lbl);
        row.add(val);
        return row;
    }
    // =========================================

    // ===== SEARCH =====
    private void searchHistory() {
        String reportID = txtReportID.getText().trim();
        Report h = repo.findById(reportID);

        if (h != null) {
            listPanel.removeAll();
            /////// =======ShowBtn=======///
            if (h.getStatus().equals("Resolved")) {
                listPanel.add(buildCard(h, false));
            } else {
                listPanel.add(buildCard(h, true));
            }

            /////////////////////////////////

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
        if (CheckLogIn.getCurrentUser() == null) {
            controller.showLoginPage();
            return;
        }

        listPanel.removeAll();

        // 4. ดึง Report, กรองเฉพาะงานตัวเอง, และเริ่มจัดเรียง (Sort)
        List<Report> myQueue = repo.getAll().stream()
                // กรองเฉพาะงานของฉัน
                .filter(r -> myTechID.equals(r.getTechnicianID()))
                // ซ่อนงานที่ทำเสร็จแล้ว
                .filter(r -> !"Resolved".equalsIgnoreCase(r.getStatus()))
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
            listPanel.add(buildCard(h, true));
            listPanel.add(Box.createVerticalStrut(8));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ==========Show Resolved History===============

    public void showResolvedHistory() {
        if (CheckLogIn.getCurrentUser() == null) {
            controller.showLoginPage();
            return;
        }

        listPanel.removeAll();

        // 4. ดึง Report, กรองเฉพาะงานตัวเอง, และเริ่มจัดเรียง (Sort)
        List<Report> myQueue = repo.getAll().stream()
                // กรองเฉพาะงานของฉัน
                .filter(r -> myTechID.equals(r.getTechnicianID()))
                // ซ่อนงานที่กำลังทำ
                .filter(r -> !"Inprocess".equalsIgnoreCase(r.getStatus()))
                // จัดเรียงคิวแบบ 2 ชั้น (Priority -> Deadline)
                .sorted((r1, r2) -> {
                    return Integer.compare(r1.getDaysToResolve(), r2.getDaysToResolve());
                })
                .collect(Collectors.toList());

        // 5. วาดการ์ดลง GUI
        for (Report h : myQueue) {
            listPanel.add(buildCard(h, false));
            listPanel.add(Box.createVerticalStrut(8));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ===== REFRESH =====
    public void refreshTable() {

        // Update current user context
        currentUser = CheckLogIn.getCurrentUser();
        if (currentUser != null) {
            myTechID = currentUser.getMemberID();
            techName = currentUser.getName();
            priorityMap.clear();
            if (currentUser.getAssignedReports() != null) {
                for (Members.AssignedReport ar : currentUser.getAssignedReports()) {
                    priorityMap.put(String.valueOf(ar.getReportID()), ar.getPriority());
                }
            }
        }

        revalidate();
        repaint();
        showAllHistory();
    }
}