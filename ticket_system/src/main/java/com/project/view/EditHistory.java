package com.project.view;

import javax.swing.JComboBox;

import com.project.controllers.PageController;
import com.project.repository.AddNewReport;


import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JScrollPane;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;


import com.project.controllers.FetchHistory;
import com.project.controllers.FetchIssueType;
import com.project.model.History;
import com.project.model.IssueCategory;

import com.project.model.IssueType;


import java.util.List;

public class EditHistory extends JPanel {
    private PageController controller;
    private AddNewReport save;
    private HistoryGUI History;
    private final JTextField reportIdField = new JTextField(15);
    private final JTextField equipmentIdField = new JTextField(15);
    private final JTextField equipmentNameField = new JTextField(15);
    private final JComboBox<String> issueTypeCombo = new JComboBox<>();
    private final JComboBox<String> issueDetailCombo = new JComboBox<>();
    private final JTextArea issueDescriptionArea = new JTextArea(2, 14);
    private final JTextArea issueReportedArea = new JTextArea(3, 18);

    private final List<IssueCategory> allIssueType;

    public EditHistory(PageController controller) {
        this.controller = controller;
        this.History = new HistoryGUI(controller);
        this.save = new AddNewReport();

        setBackground(controller.getBackground());
        setSize(900, 800);
        setLayout(new BorderLayout());

        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 12));
        center.setBackground(controller.getCardBackground());

        Dimension d = new Dimension(250, 600);
        center.setPreferredSize(d);
        center.setMaximumSize(d);
        center.setMinimumSize(d);

        Box box = new Box(BoxLayout.Y_AXIS);
        box.add(Box.createVerticalGlue());
        box.add(center);
        box.add(Box.createVerticalGlue());

        add(box);
        center.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        reportIdField.setEditable(false);

        allIssueType = FetchIssueType.getIssueTypes();
        if (allIssueType != null) {
            for (IssueCategory issue : allIssueType) {
                issueTypeCombo.addItem(issue.getType());
            }
        }

        issueDescriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        issueDescriptionArea.setEditable(false);
        issueDescriptionArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        issueReportedArea.setLineWrap(true);
        issueReportedArea.setWrapStyleWord(true);
        issueReportedArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        issueTypeCombo.addActionListener(e -> refreshIssue());
        issueDetailCombo.addActionListener(e -> refreshIssueDescription());

        center.add(new JLabel("Report ID"));
        center.add(reportIdField);

        center.add(new JLabel("Equipment ID"));
        center.add(equipmentIdField);

        center.add(new JLabel("Equipment Name"));
        center.add(equipmentNameField);

        center.add(new JLabel("Issue Type"));
        center.add(issueTypeCombo);

        center.add(new JLabel("Issue Detail"));
        center.add(issueDetailCombo);

        center.add(new JLabel("Issue Description"));
        center.add(new JScrollPane(issueDescriptionArea));

        center.add(new JLabel("Issue Reported"));
        center.add(new JScrollPane(issueReportedArea));

        JButton saveButton = new JButton("Save Ticket");
        saveButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        saveButton.setPreferredSize(new Dimension(199, 35));
        saveButton.setBackground(new Color(0, 0, 0));
        saveButton.setForeground(new Color(255, 255, 255));
        saveButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        saveButton.addActionListener(e -> saveEditedTicket());

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cancelButton.setPreferredSize(new Dimension(199, 35));
        cancelButton.setBackground(new Color(0, 0, 0));
        cancelButton.setForeground(new Color(255, 255, 255));
        cancelButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        cancelButton.addActionListener(e -> controller.showHistoryPage());

        center.add(saveButton);
        center.add(cancelButton);

        if (issueTypeCombo.getItemCount() > 0) {
            issueTypeCombo.setSelectedIndex(0);
            refreshIssue();
        }
    }

    public void loadHistory(String reportID) {
        if (reportID == null || reportID.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invalid Report ID.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        History history = FetchHistory.getHistoryByReportID(reportID);
        if (history == null) {
            JOptionPane.showMessageDialog(this, "Report ID not found.", "Not Found", JOptionPane.WARNING_MESSAGE);
            return;
        }

        reportIdField.setText(history.getReportID());
        equipmentIdField.setText(history.getEquipmentID());
        equipmentNameField.setText(history.getEquipmentName());
        issueReportedArea.setText(history.getIssueReported());

        setIssueSelectionByIssueId(history.getIssueID());
    }

    private void refreshIssue() {
        int selectedTypeIndex = issueTypeCombo.getSelectedIndex();
        if (selectedTypeIndex < 0 || allIssueType == null || allIssueType.isEmpty()) {
            issueDetailCombo.removeAllItems();
            issueDescriptionArea.setText("");
            return;
        }

        issueDetailCombo.removeAllItems();
        List<IssueType> details = allIssueType.get(selectedTypeIndex).getIssueTypes();

        for (IssueType detail : details) {
            issueDetailCombo.addItem(detail.getIssueTypeName());
        }

        if (!details.isEmpty()) {
            issueDetailCombo.setSelectedIndex(0);
            issueDescriptionArea.setText(details.get(0).getIssueDescription());
        } else {
            issueDescriptionArea.setText("");
        }
    }

    private void refreshIssueDescription() {
        int selectedTypeIndex = issueTypeCombo.getSelectedIndex();
        int selectedDetailIndex = issueDetailCombo.getSelectedIndex();

        if (selectedTypeIndex < 0 || selectedDetailIndex < 0 || allIssueType == null || allIssueType.isEmpty()) {
            issueDescriptionArea.setText("");
            return;
        }

        List<IssueType> details = allIssueType.get(selectedTypeIndex).getIssueTypes();
        if (selectedDetailIndex < details.size()) {
            issueDescriptionArea.setText(details.get(selectedDetailIndex).getIssueDescription());
        }
    }

    private void setIssueSelectionByIssueId(String issueID) {
        if (issueID == null || allIssueType == null) {
            return;
        }

        for (int i = 0; i < allIssueType.size(); i++) {
            List<IssueType> details = allIssueType.get(i).getIssueTypes();
            for (int j = 0; j < details.size(); j++) {
                if (issueID.equals(details.get(j).getIssueTypeID())) {
                    issueTypeCombo.setSelectedIndex(i);
                    refreshIssue();
                    issueDetailCombo.setSelectedIndex(j);
                    refreshIssueDescription();
                    return;
                }
            }
        }
    }

    private void saveEditedTicket() {
        String reportID = reportIdField.getText().trim();
        String equipmentID = equipmentIdField.getText().trim();
        String equipmentName = equipmentNameField.getText().trim();
        String issueReported = issueReportedArea.getText().trim();

        int typeIndex = issueTypeCombo.getSelectedIndex();
        int detailIndex = issueDetailCombo.getSelectedIndex();

        if (reportID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select report by Report ID first.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (equipmentID.isEmpty() || equipmentName.isEmpty() || issueReported.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all required fields.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (typeIndex < 0 || detailIndex < 0 || allIssueType == null || allIssueType.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select issue type and detail.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String issueID = allIssueType.get(typeIndex).getIssueTypes().get(detailIndex).getIssueTypeID();

        boolean updated = save.updateReport(reportID, equipmentID, equipmentName, issueReported, issueID);

        if (updated) {
            JOptionPane.showMessageDialog(this, "Report updated successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                    controller.showHistoryPage();
                    History.refreshTable();
                    
                
        } else {
            JOptionPane.showMessageDialog(this, "Report ID not found in history file.", "Not Found",
                    JOptionPane.WARNING_MESSAGE);
                    controller.showHistoryPage();
                    History.refreshTable();
        }
    }

   
}
        

