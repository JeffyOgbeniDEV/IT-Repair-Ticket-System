package com.project.view;

import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;

//use library JdateChooser for select date
import com.toedter.calendar.JDateChooser;
import java.util.Date;

import com.project.controllers.PageController;
import com.project.controllers.SubmitIssue;


import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import com.project.repository.FetchIssueType;
import com.project.model.IssueCategory;

import com.project.model.IssueType;

import java.util.List;

public class InputGUI extends JPanel {

    private SubmitIssue submit = new SubmitIssue();

    public InputGUI(PageController controller) {

        this.setBackground(controller.getBackground());
        this.setSize(900, 800);
        this.setBackground(controller.getBackground());
        this.setLayout(new BorderLayout());

        // Title
        JLabel Title = new JLabel("IT Help Desk", JLabel.CENTER);
        Title.setForeground(controller.getTitleColor());
        Title.setBackground(controller.getBackground());
        Title.setOpaque(true);
        Title.setFont(new Font("Segoe UI", Font.BOLD, 60));
        Title.setBounds(200, 25, 500, 30);
        Title.setBorder(new EmptyBorder(50, 0, 10, 0));
        Title.setHorizontalAlignment(JLabel.CENTER);
        // Title

        JPanel Top = new JPanel();// for title
        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 12));// in center
        JPanel Bottom = new JPanel();

        Top.setBackground(controller.getBackground());
        Center.setBackground(controller.getCardBackground());
        Bottom.setBackground(controller.getBackground());
     

        Top.add(Title, BorderLayout.SOUTH);
        this.add(Top, BorderLayout.NORTH);
        this.add(Bottom, BorderLayout.SOUTH);
      

        Bottom.setPreferredSize(new Dimension(900, 50));
        // Locked Center Panel Size and position
        Dimension d = new Dimension(285, 630);
        Center.setPreferredSize(d);
        Center.setMaximumSize(d);
        Center.setMinimumSize(d);

        Box box = new Box(BoxLayout.Y_AXIS);
        box.add(Box.createVerticalGlue());
        box.add(Center);
        box.add(Box.createVerticalGlue());

        this.add(box);
        Center.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        // Locked Center Panel Size and position

        // Center Box Components
        JLabel Name = new JLabel("Reporter Name               ");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea nameInput = new JTextArea();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setLineWrap(true);
        nameInput.setWrapStyleWord(true);
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        nameInput.setPreferredSize(new Dimension(160, 25));

        ////////////////////////////////////////////////////////////////////////////////////////////////
        /// ///add Equipment ID + Equipment Name
        JLabel eQId = new JLabel("EquipmentID               ");
        eQId.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JTextField equipmentID = new JTextField(16);

        JLabel eQName = new JLabel("Equipment Name               ");
        eQName.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField equipmentName = new JTextField(16);

        // Dropdown menu for issue report FETCH ISSUE TYPE FROM JSON
        JLabel Hardware = new JLabel("Hardware");
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JComboBox<String> issueType = new JComboBox<>();
        issueType.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JComboBox<String> issueDetail = new JComboBox<>();
        issueDetail.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        List<IssueCategory> allIssueType = FetchIssueType.getIssueTypes();

        if (allIssueType != null && !allIssueType.isEmpty()) {

            for (IssueCategory issue : allIssueType) {
                issueType.addItem(issue.getType());
            }
        }

        issueType.addActionListener(e -> {

            int selectedIndex = issueType.getSelectedIndex();

            if (selectedIndex < 0)
                return;

            issueDetail.removeAllItems();

            List<IssueType> details = allIssueType.get(selectedIndex).getIssueTypes();

            for (IssueType de : details) {
                issueDetail.addItem(de.getIssueTypeName());
            }

        });

        JLabel issueDescriptionLabel = new JLabel("Issue Description");
        issueDescriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea issueDescriptionArea = new JTextArea(2, 15);
        issueDescriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        issueDescriptionArea.setEditable(false);
        issueDescriptionArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        issueDetail.addActionListener(e -> {

            int selectedIssueTypeIndex = issueType.getSelectedIndex();
            int selectedIssueDetailIndex = issueDetail.getSelectedIndex();

            if (selectedIssueTypeIndex < 0 || selectedIssueDetailIndex < 0)
                return;

            List<IssueType> details = allIssueType.get(selectedIssueTypeIndex).getIssueTypes();

            String description = details.get(selectedIssueDetailIndex).getIssueDescription();

            issueDescriptionArea.setText(description);

        });

        //////////////////////////////////////////////////////////////////////////////////////////

        JLabel Problom = new JLabel("Problem            "); // dropdown menu depending on hardware
        Problom.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        // Deadline picker use Jdatechooseter library
        JLabel Deadline = new JLabel("Deadline              "); // date picker
        Deadline.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JDateChooser deadlineInput = new JDateChooser();

        deadlineInput.setDateFormatString("yyyy-MM-dd");
        deadlineInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        // deadlineInput.setLineWrap(true);
        // deadlineInput.setWrapStyleWord(true);
        deadlineInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        deadlineInput.setPreferredSize(new Dimension(135, 25));

        JLabel Description = new JLabel("Extra Details    ");
        Description.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea TDescription = new JTextArea(); // text area
        TDescription.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        TDescription.setLineWrap(true);
        TDescription.setWrapStyleWord(true);
        TDescription.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        TDescription.setPreferredSize(new Dimension(234, 50));

        JButton submitButton = new JButton("Submit Ticket");
        submitButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        submitButton.setPreferredSize(new Dimension(234, 35));
        submitButton.setBackground(new Color(0, 0, 0));
        submitButton.setForeground(new Color(255, 255, 255));
        submitButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        submitButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Center Box Components

        // center add components
        Center.add(Name);
        Center.add(nameInput);

        // Eqment
        Center.add(eQId);
        Center.add(equipmentID);

        Center.add(eQName);
        Center.add(equipmentName);

        Center.add(Problom);

        ////////////////////////

        Center.add(Hardware);
        Center.add(issueType);

        Center.add(issueDetail);
        Center.add(issueDescriptionLabel);
        Center.add(issueDescriptionArea);
        //////////////////////

        // Center.add(problemDropdown);
        Center.add(Deadline);
        Center.add(deadlineInput);
        Center.add(Description);
        Center.add(TDescription);
        Center.add(submitButton);

        Center.revalidate();
        Center.repaint();
        // center add components

        ////////////////////////////////////////////////////////////////////
        // Submit Add actionListener

        submitButton.addActionListener(e -> {
            try {
                String reporterName = nameInput.getText();
                // String deadline = deadlineInput.getText();
                String describe = TDescription.getText();
                String type = (String) issueType.getSelectedItem();
                String detail = (String) issueDetail.getSelectedItem();
                String eqID = equipmentID.getText();
                String eqName = equipmentName.getText();
                // assign IssueID--------------------------------------
                int categoryIndex = issueType.getSelectedIndex();
                int detailIndex = issueDetail.getSelectedIndex();

                // กัน error ถ้าไม่เลือก
                if (categoryIndex < 0 || detailIndex < 0) {
                    return;
                }

                // loop all issue -> select category -> loop all selected issueType list ->
                // selected -> get ID from selected
                IssueType selectedIssue = allIssueType.get(categoryIndex) // array[selected]
                        .getIssueTypes() // issueType list array[selected category][not select]
                        .get(detailIndex); // Selected array[selected category][Type selected]

                String issueID = selectedIssue.getIssueTypeID(); // getTypeID

                // -----------------------------------------------------------------
                // assign deadline

                // -----------------------------------------------------------------

                Date reportedDate = new Date(); // วันที่แจ้งซ่อม
                Date deadlineDate = deadlineInput.getDate();

                submit.submitIssue(
                        reporterName,
                        describe,
                        issueID,
                        eqID,
                        eqName,
                        reportedDate,
                        deadlineDate);
                javax.swing.JOptionPane.showMessageDialog(null, "Save New Report!", "Success",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
                // Clear all fields after submission
                nameInput.setText("");
                equipmentID.setText("");
                equipmentName.setText("");
                issueType.setSelectedIndex(-1);
                issueDetail.removeAllItems();
                issueDescriptionArea.setText("");
                deadlineInput.setDate(null);
                TDescription.setText("");
            
                controller.showHistoryPage();

                
            } catch (Exception ex) {
                
                javax.swing.JOptionPane.showMessageDialog(null, ex.getMessage(), "Error(Data not complete Or Error deadline)",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }

}
