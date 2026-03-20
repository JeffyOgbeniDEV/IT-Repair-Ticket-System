package com.project.view;

import com.project.controllers.PageController;
import com.project.model.Report;
import com.project.repository.JsonReportRepository;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TechnicianPage extends JPanel {

    private JTextField txtReportID;
    private JPanel listPanel;
    private PageController controller;

    private JsonReportRepository repo = new JsonReportRepository();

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

        LeftPanel.add(infoRow("Report ID:",  h.getReportID()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Equipment:",  h.getEquipmentName()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Issue:",      h.getIssueReported()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Technician:", h.getTechnicianID()));
        LeftPanel.add(Box.createVerticalStrut(4));
        LeftPanel.add(infoRow("Date:",       String.valueOf(h.getReportedDate())));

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
        //btnP.addActionListener(e -> change status);

        JButton btnDone = new JButton("Resolved");
        btnDone.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDone.setBackground(new Color(39, 174, 96));
        btnDone.setForeground(Color.BLACK);
        btnDone.setPreferredSize(new Dimension(100, 30));
        btnDone.setFocusPainted(false);
        btnDone.setBorderPainted(false);
        btnDone.setOpaque(true);
        //btnDone.addActionListener(e -> change status);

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
        Report h =  repo.getHistoryByReportID(reportID);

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

    // ===== REFRESH =====
    public void refreshTable() {
        showAllHistory();
    }
}