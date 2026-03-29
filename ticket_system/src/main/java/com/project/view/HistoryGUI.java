package com.project.view;

import com.project.controllers.CheckLogIn;
import com.project.controllers.PageController;
import com.project.model.Members;
import com.project.model.Report;
import com.project.repository.FetchMember;
import com.project.repository.JsonReportRepository;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class HistoryGUI extends JPanel {

    private JTextField txtReportID;
    private JPanel listPanel;
    private PageController controller;
    private JsonReportRepository repo = new JsonReportRepository();

    public HistoryGUI(PageController controller) {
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

        JButton btnShowInProcess = new JButton("On Going");
        btnShowInProcess.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnShowInProcess.setBackground(new Color(241, 196, 15));
        btnShowInProcess.setForeground(Color.BLACK);
        btnShowInProcess.setPreferredSize(new Dimension(90, 32));
        btnShowInProcess.setFocusPainted(false);
        btnShowInProcess.setBorderPainted(false);
        btnShowInProcess.setOpaque(true);
        btnShowInProcess.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        top.add(searchLabel);
        top.add(txtReportID);
        top.add(btnSearch);
        top.add(btnShowAll);
        top.add(btnShowInProcess);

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
        btnShowInProcess.addActionListener(e -> showInProcessHistory());
        showAllHistory();

        //================Add refresh report After Edit===================
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshTable();
            }
        });
    }

    // ===== CARD BUILDER =====
    private JPanel buildCard(Report h) {
        JPanel card = new JPanel(new BorderLayout(0, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));


        //=================Fetch Tech DAta ================
            FetchMember myTechData = new FetchMember();
        String techId = h.getTechnicianID();
        String techName = "Unassigned"; 

        
        if (techId != null && !techId.trim().isEmpty()) {
            Members currentTech = myTechData.getMemberByID(techId);
            
            if (currentTech != null && currentTech.getName() != null) {
                techName = currentTech.getName();
            }
        }
        //==================================================
 

        // ===== LEFT: info rows =====
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new EmptyBorder(0, 0, 0, 12));

        infoPanel.add(infoRow("Report ID",  h.getReportID()));
        infoPanel.add(Box.createVerticalStrut(4));
        infoPanel.add(infoRow("Equipment",  h.getEquipmentName()));
        infoPanel.add(Box.createVerticalStrut(4));
        infoPanel.add(infoRow("Issue",      h.getIssueReported()));
        infoPanel.add(Box.createVerticalStrut(4));
        infoPanel.add(infoRow("Technician",techName));
        infoPanel.add(Box.createVerticalStrut(4));
        infoPanel.add(infoRow("Date",String.valueOf(h.getReportedDate())));

        card.add(infoPanel, BorderLayout.CENTER);

        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setPreferredSize(new Dimension(110, 0));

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

        JButton btnEdit = new JButton("Edit");
        btnEdit.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnEdit.setBackground(new Color(241, 196, 15));
        btnEdit.setForeground(new Color(30, 30, 30));
        btnEdit.setPreferredSize(new Dimension(80, 30));
        btnEdit.setFocusPainted(false);
        btnEdit.setBorderPainted(false);
        btnEdit.setOpaque(true);
        btnEdit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnEdit.addActionListener(e -> controller.openEditPage(h));

        JPanel bottomRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottomRight.setBackground(Color.WHITE);

        
        if(CheckLogIn.getCurrentUser() != null && "ADMIN".equals(CheckLogIn.getCurrentUser().getRole())) {
            bottomRight.add(btnEdit);
        }

        rightPanel.add(topRight, BorderLayout.NORTH);
        rightPanel.add(bottomRight, BorderLayout.SOUTH);

        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }

    // ===== INFO ROW =====
    private JPanel infoRow(String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JLabel lbl = new JLabel(label + ":");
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
    public void showAllHistory() {
        listPanel.removeAll();

        for (Report h : repo.getAll()) {
            listPanel.add(buildCard(h));
            listPanel.add(Box.createVerticalStrut(8));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ===== SHOW IN PROCESS =====
    public void showInProcessHistory() {

        listPanel.removeAll();

      
        // 1. ดึง Report, กรองเฉพาะงานตัวเอง, และเริ่มจัดเรียง (Sort)
        List<Report> myQueue = repo.getAll().stream()
                .filter(r -> !"Resolved".equalsIgnoreCase(r.getStatus()))
                .collect(Collectors.toList());

        // 2. วาดการ์ดลง GUI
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