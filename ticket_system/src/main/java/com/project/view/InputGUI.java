package com.project.view;

import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;

import com.project.controllers.PageController;
import com.project.model.Option;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import com.project.controllers.FetchIssueType;
import com.project.model.Issue;
import com.project.model.IssueDetail;
import java.util.List;

public class InputGUI extends JPanel {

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
        Title.setBounds(200, 25, 500, 50);
        Title.setBorder(new EmptyBorder(100, 0, 10, 0));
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

        Bottom.setPreferredSize(new Dimension(900, 100));
        // Locked Center Panel Size and position
        Dimension d = new Dimension(285, 525);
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
        JLabel Name = new JLabel("Name               ");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea nameInput = new JTextArea();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setLineWrap(true);
        nameInput.setWrapStyleWord(true);
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        nameInput.setPreferredSize(new Dimension(160, 25));

        ////////////////////////////////////////////////////////////////////////////////////////////////
        // Dropdown menu for issue report FETCH ISSUE TYPE FROM JSON

        JLabel Hardware = new JLabel("Hardware          ");
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JComboBox<String> issueType = new JComboBox<>();
        JLabel problem = new JLabel("Problem            ");
        problem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JComboBox<String> issueDetail = new JComboBox<>();

        List<Issue> allIssueType = FetchIssueType.getAllIssueType();

        for (Issue issue : allIssueType) {
            issueType.addItem(issue.getType());
        }

        issueType.addActionListener(e -> {

            int selectedIndex = issueType.getSelectedIndex();

            issueDetail.removeAllItems();

            List<IssueDetail> details = allIssueType.get(selectedIndex).getAllIssue();

            for (IssueDetail de : details) {
                issueDetail.addItem(de.getIssueTypeName());

            }

        });

        JLabel issueDescriptionLabel = new JLabel("Issue Description");
        issueDescriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea issueDescriptionArea = new JTextArea(3,20);
        issueDescriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        issueDescriptionArea.setEditable(false);
        
            issueDetail.addActionListener(e -> {

                int selectedIssueTypeIndex = issueType.getSelectedIndex();
                int selectedIssueDetailIndex = issueDetail.getSelectedIndex();

                if (selectedIssueTypeIndex >= 0 && selectedIssueDetailIndex >= 0) {

                    List<IssueDetail> details = allIssueType.get(selectedIssueTypeIndex).getAllIssue();

                    String description = details.get(selectedIssueDetailIndex).getIssueDescription();

                    issueDescriptionArea.setText(description);
                }
            });
        

        //////////////////////////////////////////////////////////////////////////////////////////

        JLabel Problom = new JLabel("Problem            "); // dropdown menu depending on hardware
        Problom.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        // Deadline picker
        JLabel Deadline = new JLabel("Deadline              "); // date picker
        Deadline.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JTextArea deadlineInput = new JTextArea("DD/MM/YYYY");
        deadlineInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        deadlineInput.setLineWrap(true);
        deadlineInput.setWrapStyleWord(true);
        deadlineInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        deadlineInput.setPreferredSize(new Dimension(135, 25));

        JLabel Description = new JLabel("Extra Details    ");
        Description.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea TDescription = new JTextArea(); // text area
        TDescription.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        TDescription.setLineWrap(true);
        TDescription.setWrapStyleWord(true);
        TDescription.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        TDescription.setPreferredSize(new Dimension(234, 70));

        JButton submitButton = new JButton("Submit Ticket");
        submitButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        submitButton.setPreferredSize(new Dimension(234, 35));
        submitButton.setBackground(new Color(0, 0, 0));
        submitButton.setForeground(new Color(255, 255, 255));
        submitButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        // Center Box Components

        // center add components
        Center.add(Name);
        Center.add(nameInput);
        
        Center.add(Problom);

        ////////////////////////

        Center.add(Hardware);
        Center.add(issueType);
        Center.add(problem);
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

    }

}
