package com.project.view;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JMenuBar;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;

import com.project.controllers.CheckLogIn;
import com.project.controllers.PageController;
import com.project.model.Members;

public class MenuBar extends JMenuBar {

    private  JLabel profile = new JLabel();
    public MenuBar(PageController controller) {

        // temporary menu bar for testing page navigation

        JMenu mainMenu = new JMenu("Page");
        JMenuItem mainPage = new JMenuItem("Main Page");
        JMenuItem historyPage = new JMenuItem("History Page");
        JMenuItem technicianPage = new JMenuItem("Technician Page");

 
        mainMenu.add(mainPage);
        mainMenu.add(historyPage);
        mainMenu.add(technicianPage);
        mainMenu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // add logout
        JButton logOut = new JButton("Log Out");
        logOut.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logOut.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        logOut.setBackground(new Color(0, 0, 0));
        logOut.setForeground(new Color(255, 255, 255));

        JButton loginPage = new JButton("Log In");
        loginPage.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginPage.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginPage.setBackground(new Color(0, 0, 0));
        loginPage.setForeground(new Color(255, 255, 255));

        loginPage.addActionListener(e -> controller.showLoginPage());
        mainPage.addActionListener(e -> controller.showMainPage());
        historyPage.addActionListener(e -> controller.showHistoryPage());
        technicianPage.addActionListener(e -> controller.showTechnicianPage());

        // Log out action
        logOut.addActionListener(e -> {
            if (CheckLogIn.getCurrentUser() == null) {
                JOptionPane.showMessageDialog(null, "No user is currently logged in.");}
            else {
            int confirmLogout = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to log out?",
                    "Log out",
                    JOptionPane.OK_CANCEL_OPTION);

            if (confirmLogout == JOptionPane.OK_OPTION) {
                CheckLogIn.clear();
                controller.showLoginPage();
                updateUser();
                controller.updatePageUser();
            }
        }
            

        });
    this.add(mainMenu);
    this.add(Box.createHorizontalGlue());
    this.add(loginPage);
    this.add(logOut);
        
        //add name at menu bar when logIn
        
      //  this.add(profile);

        

    }

    ///======Update menuBar when logIn========
    public void updateUser() {
        Members user = CheckLogIn.getCurrentUser();

        if (user != null) {
            profile.setText(user.getName());
        }else{
             profile.setText("");
        }
        revalidate();
        repaint();
    }

   

}
