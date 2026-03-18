package com.project.view;

import com.project.controllers.PageController;
import com.project.model.*;
import com.project.repository.FetchIssueType;
import com.project.service.IssueService;



import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Date;

import com.toedter.calendar.JDateChooser;

public class EditPage extends JPanel {

    private History currentHistory;
    private PageController controller;

    private JLabel lblReportID = new JLabel();
    private JLabel lblName = new JLabel();
    private JLabel lblEquipment = new JLabel();

    private JComboBox<String> issueType = new JComboBox<>();
    private JComboBox<String> issueDetail = new JComboBox<>();

    private JDateChooser deadlineInput = new JDateChooser();

    private JButton btnSave = new JButton("Save");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnBack = new JButton("Back");

    private List<IssueCategory> allIssueType;

    public EditPage(PageController controller) {
        this.controller = controller;

        setLayout(new GridLayout(8, 2, 10, 10));

        // ===== LOAD ISSUE TYPE =====
        allIssueType = FetchIssueType.getIssueTypes();

        if (allIssueType != null) {
            for (IssueCategory issue : allIssueType) {
                issueType.addItem(issue.getType());
            }
        }

        issueType.addActionListener(e -> {
            int index = issueType.getSelectedIndex();
            issueDetail.removeAllItems();

            if (index >= 0) {
                for (IssueType it : allIssueType.get(index).getIssueTypes()) {
                    issueDetail.addItem(it.getIssueTypeName());
                }
            }
        });

        // ===== UI =====
        add(new JLabel("Report ID:"));
        add(lblReportID);

        add(new JLabel("Reporter:"));
        add(lblName);

        add(new JLabel("Equipment:"));
        add(lblEquipment);

        add(new JLabel("Issue Type:"));
        add(issueType);

        add(new JLabel("Issue Detail:"));
        add(issueDetail);

        add(new JLabel("Deadline:"));
        deadlineInput.setDateFormatString("yyyy-MM-dd");
        add(deadlineInput);

        add(btnSave);
        add(btnDelete);
        add(btnBack);

        // ===== ACTION =====
        btnBack.addActionListener(e -> controller.showHistoryPage());
        btnSave.addActionListener(e -> saveEdit());
        btnDelete.addActionListener(e -> deleteReport());
    }

    // ===== SET DATA =====
    public void setData(History h) {
    this.currentHistory = h;

    lblReportID.setText(h.getReportID());
    lblName.setText(h.getReporterName());
    lblEquipment.setText(h.getEquipmentName());

    deadlineInput.setDate(h.getDeadline());

    //set issue เดิม
    String issueID = h.getIssueID();

    for (int i = 0; i < allIssueType.size(); i++) {
        List<IssueType> details = allIssueType.get(i).getIssueTypes();

        for (int j = 0; j < details.size(); j++) {
            if (details.get(j).getIssueTypeID().equals(issueID)) {

                issueType.setSelectedIndex(i);

                //  detail โหลดก่อน
                issueDetail.removeAllItems();
                for (IssueType it : details) {
                    issueDetail.addItem(it.getIssueTypeName());
                }

                issueDetail.setSelectedIndex(j);
                return;
            }
        }
    }
}

    // ===== SAVE =====
    private void saveEdit() {
        try {
            Date deadline = deadlineInput.getDate();

            if (deadline == null || deadline.before(new Date())) {
                JOptionPane.showMessageDialog(this,
                        "Deadline must be in the future!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int typeIndex = issueType.getSelectedIndex();
            int detailIndex = issueDetail.getSelectedIndex();

            IssueType selected = allIssueType.get(typeIndex)
                    .getIssueTypes()
                    .get(detailIndex);

            // update object
            currentHistory.setIssueID(selected.getIssueTypeID());
            currentHistory.setDeadline(deadline);

            long diff = deadline.getTime() - new Date().getTime();
            int days = (int) (diff / (1000 * 60 * 60 * 24));
            currentHistory.setDaysToResolve(days);

            IssueService service = new IssueService();
            service.updateIssue(currentHistory);

            JOptionPane.showMessageDialog(this, "Updated!");
            controller.showHistoryPage();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== DELETE =====
    private void deleteReport() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this report?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            IssueService service = new IssueService();
            service.deleteIssue(currentHistory.getReportID());

            JOptionPane.showMessageDialog(this, "Deleted!");
            controller.showHistoryPage();
        }
    }
}