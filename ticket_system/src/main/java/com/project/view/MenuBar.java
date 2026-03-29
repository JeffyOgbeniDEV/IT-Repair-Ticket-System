package com.project.view;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JMenuBar;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Color;

import com.project.controllers.CheckLogIn;
import com.project.controllers.PageController;

public class MenuBar extends JMenuBar {
    private JButton logOut = new JButton("Log Out");

    private JButton loginPage = new JButton("Log In");

    public MenuBar(PageController controller) {
        
        JMenu mainMenu = new JMenu("Page");
        JMenuItem mainPage = new JMenuItem("Main Page");
        JMenuItem historyPage = new JMenuItem("History Page");
        JMenuItem technicianPage = new JMenuItem("Technician Page");

        mainMenu.add(mainPage);
        mainMenu.add(historyPage);
        mainMenu.add(technicianPage);
        mainMenu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        
        logOut.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logOut.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        logOut.setBackground(new Color(0, 0, 0));
        logOut.setForeground(new Color(255, 255, 255));
        logOut.setFocusPainted(false);
        logOut.setOpaque(true);

        
        loginPage.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginPage.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginPage.setBackground(new Color(0, 0, 0));
        loginPage.setForeground(new Color(255, 255, 255));
        loginPage.setFocusPainted(false);
        loginPage.setOpaque(true);

        loginPage.addActionListener(e -> controller.showLoginPage());
        mainPage.addActionListener(e -> {
            if (!CheckLogIn.getCurrentUser().getRole().equals("ADMIN")) {
                JOptionPane.showMessageDialog(null, "You do not have permission to access the Main Page.");
            } else {
                controller.showMainPage();
            }
        });
        historyPage.addActionListener(e -> controller.showHistoryPage());
        technicianPage.addActionListener(e -> controller.showTechnicianPage());

        logOut.addActionListener(e -> {
            if (CheckLogIn.getCurrentUser() == null) {
                JOptionPane.showMessageDialog(null, "No user is currently logged in.");
            } else {
                int confirmLogout = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to log out?",
                        "Log out",
                        JOptionPane.OK_CANCEL_OPTION);

                if (confirmLogout == JOptionPane.OK_OPTION) {
                    CheckLogIn.clear();
                    controller.resetTechnicianPage();
                    controller.showLoginPage();
                    controller.updatePageUser();
                    controller.updatePageUser();
                    controller.refreshBtnLogInOut();
                }
            }
        });

        this.add(mainMenu);
        this.add(Box.createHorizontalGlue());
        

    }

    //
    public  void refreshMenubar() {

        this.remove(loginPage);
        this.remove(logOut);

        if (CheckLogIn.getCurrentUser() != null) {
            this.add(logOut);
        } else {
            this.add(loginPage);
        }

        this.revalidate();
        this.repaint();

    }

}
