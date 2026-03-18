package com.project.view;

import com.project.controllers.PageController;
import com.project.model.History;
import com.project.repository.FetchHistory;

import javax.swing.*;
import java.awt.*;

public class HistoryGUI extends JPanel {

    private JTextField txtReportID;
    private JPanel listPanel;
    private PageController controller;

    public HistoryGUI(PageController controller) {

        this.controller = controller;

        setLayout(new BorderLayout());

        // ===== TOP (Search) =====
        JPanel top = new JPanel();
        top.add(new JLabel("Report ID:"));

        txtReportID = new JTextField(10);
        JButton btnSearch = new JButton("Search");

        top.add(txtReportID);
        top.add(btnSearch);

        add(top, BorderLayout.NORTH);

        // ===== CENTER (List) =====
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(listPanel);
        add(scrollPane, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchHistory());

        // โหลดข้อมูลครั้งแรก
        showAllHistory();
    }


    private void searchHistory() {
        String reportID = txtReportID.getText();

        History h = FetchHistory.getHistoryByReportID(reportID);

        if (h != null) {
            JOptionPane.showMessageDialog(this,
                    "Report ID: " + h.getReportID() + "\n" +
                    "Equipment: " + h.getEquipmentName() + "\n" +
                    "Issue: " + h.getIssueReported(),
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "ไม่พบข้อมูล",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    public void showAllHistory() {
        listPanel.removeAll();

        for (History h : FetchHistory.getAllHistory()) {

            JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT));
            ///แก้อันนี้
            // JPanel cardBox 

            JLabel reportIDLabel = new JLabel("Report ID: " + h.getReportID() + " | ");
            JLabel equipmentLabel = new JLabel("Equipment: " + h.getEquipmentName() + " | ");
            JLabel issueLabel = new JLabel("Issue: " + h.getIssueReported());
            JLabel techLabel = new JLabel(" | Technician ID: " + h.getTechnicianID());
            JLabel statusLabel = new JLabel(" | Status: " + h.getStatus());
            JLabel dateLabel = new JLabel(" | Date: " + h.getReportedDate());
            JLabel dateToResolveLabel = new JLabel(" | Days to Resolve: " + h.getDaysToResolve());
            


            JButton btnEdit = new JButton("Edit");

            btnEdit.addActionListener(e -> {
                controller.openEditPage(h); 
            });

            item.add(reportIDLabel);
            
            item.add(btnEdit);

            listPanel.add(item);
        }

        listPanel.revalidate();
        listPanel.repaint();
    }
}