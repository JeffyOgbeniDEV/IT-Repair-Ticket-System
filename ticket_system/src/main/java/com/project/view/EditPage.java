package com.project.view;

import com.project.controllers.PageController;
import com.project.model.*;
import com.project.repository.FetchIssueType;
import com.project.service.IssueService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Date;

import com.toedter.calendar.JDateChooser;

public class EditPage extends JPanel {

    private Report currentHistory;
    private PageController controller;

    private JLabel lblReportID = new JLabel("-");
    private JLabel lblName = new JLabel("-");
    private JTextField lblEquipment = new JTextField();
    private JTextField lblEquipmentID = new JTextField();
    private JTextField issues = new JTextField();

    private JComboBox<String> issueType = new JComboBox<>();
    private JComboBox<String> issueDetail = new JComboBox<>();
    private JDateChooser deadlineInput = new JDateChooser();

    private JButton btnSave = new JButton("Save");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnBack = new JButton("Back");

    private List<IssueCategory> allIssueType;

    public EditPage(PageController controller) {
        this.controller = controller;

        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());

        // ===== CARD =====
        JPanel card = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 24, 20, 24)));
        card.setPreferredSize(new Dimension(330, 720));
        card.setMaximumSize(new Dimension(330, 720));
        card.setMinimumSize(new Dimension(330, 720));

        // ===== READ-ONLY LABELS =====
        for (JLabel lbl : new JLabel[] { lblReportID, lblName ,  }) {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            lbl.setForeground(new Color(30, 30, 30));
            lbl.setPreferredSize(new Dimension(240, 28));
            lbl.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true),
                    new EmptyBorder(2, 8, 2, 8)));
            lbl.setOpaque(true);
            lbl.setBackground(new Color(248, 248, 248));
        }

        for (JTextField lbl : new JTextField[] { lblEquipment, lblEquipmentID, issues }) {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            lbl.setForeground(new Color(30, 30, 30));
            lbl.setPreferredSize(new Dimension(240, 28));
            lbl.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true),
                    new EmptyBorder(2, 8, 2, 8)));
        }

        card.add(fieldLabel("Report ID"));
        card.add(lblReportID);

        card.add(fieldLabel("Reporter"));
        card.add(lblName);
//=================Add field Eqiuptment ID Name ==================//
        card.add(fieldLabel("EquipmentID"));
        card.add(lblEquipmentID);
        card.add(fieldLabel("Equipment"));
        card.add(lblEquipment);


        // ===== COMBOS =====
         for (JComboBox<String> combo : new JComboBox[] { issueType, issueDetail }) {
            combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            combo.setPreferredSize(new Dimension(240, 32));
            combo.setBackground(Color.WHITE);
        }

        card.add(fieldLabel("Issue Type"));
        card.add(issueType);

        card.add(fieldLabel("Issue Detail"));
        card.add(issueDetail);
   
        


        // ===== DEADLINE =====
        deadlineInput.setDateFormatString("yyyy-MM-dd");
        deadlineInput.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        deadlineInput.setPreferredSize(new Dimension(240, 32));

        card.add(fieldLabel("Deadline"));
        card.add(deadlineInput);
        card.add(fieldLabel("Issue Report"));


        // ===== BUTTONS =====
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setBackground(new Color(30, 30, 30));
        btnSave.setForeground(Color.WHITE);
        btnSave.setPreferredSize(new Dimension(240, 36));
        btnSave.setFocusPainted(false);
        btnSave.setBorderPainted(false);
        btnSave.setOpaque(true);
        btnSave.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setPreferredSize(new Dimension(240, 36));
        btnDelete.setFocusPainted(false);
        btnDelete.setBorderPainted(false);
        btnDelete.setOpaque(true);
        btnDelete.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setBackground(new Color(127, 140, 141));
        btnBack.setForeground(Color.WHITE);
        btnBack.setPreferredSize(new Dimension(240, 36));
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setOpaque(true);
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        card.add(issues);
        card.add(btnSave);
        card.add(btnDelete);
        card.add(btnBack);

        // ===== CENTER CARD =====
        Box box = new Box(BoxLayout.Y_AXIS);
        box.add(Box.createVerticalGlue());
        Box row = new Box(BoxLayout.X_AXIS);
        row.add(Box.createHorizontalGlue());
        row.add(card);
        row.add(Box.createHorizontalGlue());
        box.add(row);
        box.add(Box.createVerticalGlue());
        add(box, BorderLayout.CENTER);

        // ===== LOAD ISSUE TYPES =====
        allIssueType = FetchIssueType.getIssueTypes();
        if (allIssueType != null) {
            for (IssueCategory issue : allIssueType) {
                issueType.addItem(issue.getType());
            }
        }

        issueType.addActionListener(e -> {
            int index = issueType.getSelectedIndex();
            issueDetail.removeAllItems();
            if (index >= 0 && allIssueType != null) {
                for (IssueType it : allIssueType.get(index).getIssueTypes()) {
                    issueDetail.addItem(it.getIssueTypeName());
                }
            }
        });

        btnBack.addActionListener(e -> controller.showHistoryPage());
        btnSave.addActionListener(e -> saveEdit());
        btnDelete.addActionListener(e -> deleteReport());
    }

    // ===== SET DATA =====
    public void setData(Report h) {
        this.currentHistory = h;

        lblReportID.setText(h.getReportID());
        lblName.setText(h.getReporterName());
        lblEquipment.setText(h.getEquipmentName());
        lblEquipmentID.setText(h.getEquipmentID());
        issues.setText(h.getIssueReported());

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(h.getDeadline());
            deadlineInput.setDate(date);
        } catch (Exception e) {
            e.printStackTrace();
        }

        String issueID = h.getIssueID();

        for (int i = 0; i < allIssueType.size(); i++) {
            List<IssueType> details = allIssueType.get(i).getIssueTypes();
            for (int j = 0; j < details.size(); j++) {
                if (details.get(j).getIssueTypeID().equals(issueID)) {
                    issueType.setSelectedIndex(i);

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

        if (lblEquipment.getText() == null || lblEquipment.getText().trim().isEmpty() ||
                issues.getText() == null || issues.getText().trim().isEmpty() ||
                currentHistory.getIssueID() == null || currentHistory.getIssueID().trim().isEmpty() ||
                lblEquipmentID.getText() == null || lblEquipmentID.getText().trim().isEmpty() ||
                lblName.getText() == null || lblName.getText().trim().isEmpty() ||
               deadline == null) {
            throw new Exception("Please fill all data fields correctly."); 
        }

        // 1. Validate ข้อมูลพื้นฐาน
        if(deadline.before(new Date())){
            JOptionPane.showMessageDialog(this, "Deadline cannot be in the past.");
            return;
        }

        // 2. ดึงค่าจาก UI ลง Object
        currentHistory.setEquipmentName(lblEquipment.getText()); 
        currentHistory.setIssueReported(issues.getText()); 
        currentHistory.setEquipmentID(lblEquipmentID.getText());

        int typeIndex = issueType.getSelectedIndex();
        int detailIndex = issueDetail.getSelectedIndex();
        
        if (typeIndex >= 0 && detailIndex >= 0) {
            IssueType selected = allIssueType.get(typeIndex).getIssueTypes().get(detailIndex);
            currentHistory.setIssueID(selected.getIssueTypeID());
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        currentHistory.setDeadline(sdf.format(deadline));

        // 3. เรียก Service
        IssueService service = new IssueService();
        service.updateIssue(currentHistory); // เรียก repo.saveAll()

        JOptionPane.showMessageDialog(this, "Saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        
        // 4. กลับหน้า History และ Refresh ข้อมูล
        controller.showHistoryPage();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    // ===== DELETE =====
    private void deleteReport() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this report?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            IssueService service = new IssueService();
            service.deleteIssue(currentHistory.getReportID());
            JOptionPane.showMessageDialog(this, "Report deleted.", "Deleted",
                    JOptionPane.INFORMATION_MESSAGE);
            controller.showHistoryPage();
        }
    }

    // ===== HELPERS =====
    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(110, 110, 110));
        lbl.setPreferredSize(new Dimension(240, 18));
        return lbl;
    }
}