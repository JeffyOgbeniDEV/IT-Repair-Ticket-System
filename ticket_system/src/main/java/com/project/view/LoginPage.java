package com.project.view;

import javax.swing.border.EmptyBorder;

import com.project.controllers.CheckLogIn;
import com.project.controllers.PageController;
import com.project.model.Members;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class LoginPage extends JPanel {

    public LoginPage(PageController controller) {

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
        Title.setBorder(new EmptyBorder(200, 0, 0, 0));
        Title.setHorizontalAlignment(JLabel.CENTER);
        // Title

        JPanel Top = new JPanel();// for title
        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 15));// in center
        JPanel Bottom = new JPanel();

        Top.setBackground(controller.getBackground());
        Center.setBackground(controller.getCardBackground());
        Bottom.setBackground(controller.getBackground());

        Top.add(Title, BorderLayout.SOUTH);
        this.add(Top, BorderLayout.NORTH);
        this.add(Bottom, BorderLayout.SOUTH);

        Bottom.setPreferredSize(new Dimension(900, 100));
        // Locked Center Panel Size and position
        Dimension d = new Dimension(268, 230);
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

        JLabel Name = new JLabel("Username:");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField nameInput = new JTextField();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        nameInput.setPreferredSize(new Dimension(160, 25));

        JLabel Password = new JLabel("Password: ");
        Password.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JPasswordField passwordInput = new JPasswordField();
        passwordInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        passwordInput.setPreferredSize(new Dimension(160, 25));
        

        JLabel space1 = new JLabel("                         ");
        space1.setFont(new Font("Segoe UI", Font.PLAIN, 5));
        space1.setForeground(controller.getCardBackground());

        JButton submitButton = new JButton("Login");
        submitButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        submitButton.setPreferredSize(new Dimension(245, 35));
        submitButton.setBackground(new Color(0, 0, 0));
        submitButton.setForeground(new Color(255, 255, 255));
        submitButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        submitButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton mainButton = new JButton("Go to Main Page");
        mainButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        mainButton.setPreferredSize(new Dimension(245, 35));
        mainButton.setBackground(new Color(0, 0, 0));
        mainButton.setForeground(new Color(255, 255, 255));
        mainButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        mainButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));


        // Center Box Components

        // center add components

        Center.add(Name);
        Center.add(nameInput);
        Center.add(Password);
        Center.add(passwordInput);
        Center.add(space1);
        Center.add(submitButton);
        Center.add(mainButton);
        Center.revalidate();
        Center.repaint();
        // center add components

        /// เพิ่ม submit button action listener ส่ง username password ไปเช็คใน
        /// controller
        /// ========================Submit btn ===========================
        submitButton.addActionListener(e -> {
            try {
                Members user = CheckLogIn.login(
                        nameInput.getText(),
                        new String(passwordInput.getPassword()));
                        System.out.println(user.getRole());
                        JOptionPane.showMessageDialog(null, "LogIn Success! " + user.getName());
                        controller.getMenuBar().updateUser();
                        passwordInput.setText("");
                        nameInput.setText("");
                if (user.getRole().equals("TECHNICIAN")) {
                    controller.showTechnicianPage();
                } else {
                    controller.showHistoryPage();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
                controller.showLoginPage();
            }
        });

          mainButton.addActionListener(e -> {
                    controller.showMainPage();
                });

        passwordInput.addActionListener(e -> {
            submitButton.doClick();
        });

        nameInput.addActionListener(e -> {
            submitButton.doClick();
        });

    }

}
