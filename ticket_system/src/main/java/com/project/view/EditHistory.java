package com.project.view;

import javax.swing.JComboBox;



//use library JdateChooser for select date


import com.project.controllers.PageController;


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
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

import com.project.controllers.FetchIssueType;
import com.project.model.IssueCategory;

import com.project.model.IssueType;

import java.util.List;

public class EditHistory extends JPanel {
    private static int historyID = 100000;

    public EditHistory(PageController controller) {

        this.setBackground(controller.getBackground());
        this.setSize(900, 800);
        this.setBackground(controller.getBackground());
        this.setLayout(new BorderLayout());

        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 12));// in center
        JPanel Bottom = new JPanel();

        Center.setBackground(controller.getCardBackground());
        Bottom.setBackground(controller.getBackground());

   

        Bottom.setPreferredSize(new Dimension(900, 100));
        // Locked Center Panel Size and position
        Dimension d = new Dimension(285, 1000);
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

        // Equipment Name + Equipment ID
        JLabel eQId = new JLabel(" EquipmentID               ");
        JTextField equipmentID = new JTextField(15);
        JLabel eQName = new JLabel(" Equipment Name               ");
        JTextField equipmentName = new JTextField(15);

        // Dropdown menu for issue report FETCH ISSUE TYPE FROM JSON
        JLabel Hardware = new JLabel("Hardware");
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JComboBox<String> issueType = new JComboBox<>();
        JComboBox<String> issueDetail = new JComboBox<>();

        List<IssueCategory> allIssueType = FetchIssueType.getIssueTypes();

        if (allIssueType != null && !allIssueType.isEmpty()) {

            for (IssueCategory issue : allIssueType) {
                issueType.addItem(issue.getType());
            }
        }

        JLabel issueDescriptionLabel = new JLabel("Issue Description");
        issueDescriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea issueDescriptionArea = new JTextArea(2, 15);
        issueDescriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        issueDescriptionArea.setEditable(false);
        issueDescriptionArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        issueType.addActionListener(e -> {

            int selectedIndex = issueType.getSelectedIndex();

            if (selectedIndex < 0)
                return;

            issueDetail.removeAllItems();

            List<IssueType> details = allIssueType.get(selectedIndex).getIssueTypes();

            for (IssueType de : details) {
                issueDetail.addItem(de.getIssueTypeName());
            }

            if (!details.isEmpty()) {
                issueDescriptionArea.setText(details.get(0).getIssueDescription());
            } else {
                issueDescriptionArea.setText("");
            }

        });

        issueDetail.addActionListener(e -> {

            int selectedIssueTypeIndex = issueType.getSelectedIndex();
            int selectedIssueDetailIndex = issueDetail.getSelectedIndex();

            if (selectedIssueTypeIndex < 0 || selectedIssueDetailIndex < 0)
                return;

            List<IssueType> details = allIssueType.get(selectedIssueTypeIndex).getIssueTypes();

            String description = details.get(selectedIssueDetailIndex).getIssueDescription();

            issueDescriptionArea.setText(description);

        });

        // Initialize dependent dropdown/description for the default selected category.
        if (issueType.getItemCount() > 0) {
            issueType.setSelectedIndex(0);
        }

        //////////////////////////////////////////////////////////////////////////////////////////

        JLabel Problom = new JLabel("Problem            "); // dropdown menu depending on hardware
   

       

    

        JButton submitButton = new JButton("Save Ticket");
        submitButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        submitButton.setPreferredSize(new Dimension(234, 35));
        submitButton.setBackground(new Color(0, 0, 0));
        submitButton.setForeground(new Color(255, 255, 255));
        submitButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        // Center Box Components

        // center add components
  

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
   
        Center.add(submitButton);

        Center.revalidate();
        Center.repaint();
        // center add components

        ////////////////////////////////////////////////////////////////////
        // Submit Add actionListener

        submitButton.addActionListener(e -> {
            try {
             
                
                // String deadline = deadlineInput.getText();
         
                String type = (String) issueType.getSelectedItem();
                String detail = (String) issueDetail.getSelectedItem();
                String eqID = equipmentID.getText().trim();
                String eqName = equipmentName.getText().trim();
                // assign IssueID--------------------------------------
                int categoryIndex = issueType.getSelectedIndex();
                int detailIndex = issueDetail.getSelectedIndex();

                // กัน error ถ้าไม่เลือก
                if (categoryIndex < 0 || detailIndex < 0) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Please select issue type and detail.", "Validation",
                            javax.swing.JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (eqID.isEmpty() || eqName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Please complete all required fields.", "Validation",
                            javax.swing.JOptionPane.WARNING_MESSAGE);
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

               // SubmitIssue.submitNewIssue(reporterName, eqID, eqName, type, detail, issueID);
                javax.swing.JOptionPane.showMessageDialog(null, "Save New Report!", "Success",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);

                
            } catch (Exception ex) {
                
                javax.swing.JOptionPane.showMessageDialog(null, ex.getMessage(), "Error(Data not complete Or Error deadline)",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }

        });
    }

}
