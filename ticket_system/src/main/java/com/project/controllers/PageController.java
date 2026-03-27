package com.project.controllers;

import com.project.model.*;

import com.project.view.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;


public class PageController {
    private JFrame frame;
    private JPanel rootPanel;
    private MenuBar menuBar;
    private InputGUI inputGUI;
    private LoginPage loginPage;
    private HistoryGUI history;
    private EditPage editPage;
    private TechnicianPage technicianPage;
    private Color background = new Color(245, 245, 245);
    private Color cardbackground = new Color(255, 255, 255);
    private Color Titlecolor = new Color(44, 44, 44);

    public PageController() {

        menuBar = new MenuBar(this);
        loginPage = new LoginPage(this);
        inputGUI = new InputGUI(this);
        history = new HistoryGUI(this);
        editPage = new EditPage(this);

        rootPanel = new JPanel(new CardLayout());

        rootPanel.add(loginPage, "LOGIN_PAGE");
        rootPanel.add(inputGUI, "MAIN_PAGE");
        rootPanel.add(history, "HISTORY_PAGE");
        rootPanel.add(editPage, "EDIT_PAGE");

        frame = new JFrame();

        frame.setTitle("IT Repair Ticket System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1000, 900);
        frame.setBackground(background);
        // frame.add(menuBar);
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        frame.add(rootPanel);

    }

    // Start Page //
    public void start() {
        frame.setVisible(true);
        showLoginPage();
    }
    // Start Page //

    public Color getBackground() {
        return background;
    }

    public Color getCardBackground() {
        return cardbackground;
    }

    public Color getTitleColor() {
        return Titlecolor;
    }

    public void showLoginPage() {

        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "LOGIN_PAGE");
    }

    public void showMainPage() {
        if (CheckLogIn.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(null, "No user is currently logged in.");
            return;
        }
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "MAIN_PAGE");
    }

    public void showHistoryPage() {
        if (CheckLogIn.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(null, "No user is currently logged in.");
            return;
        }
         
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "HISTORY_PAGE");
        rootPanel.revalidate();
        rootPanel.repaint();
    }

    public void showTechnicianPage() {
        if (CheckLogIn.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(null, "No user is currently logged in.");
            return;
        }
        else if(!CheckLogIn.getCurrentUser().getRole().equals("TECHNICIAN")){
            JOptionPane.showMessageDialog(null, "Please use a technician account to access this page.");
            return;
        }
        else if (technicianPage == null) {
            technicianPage = new TechnicianPage(this);
            rootPanel.add(technicianPage, "TECHNICIAN_PAGE");
        }
        else{
            updateUser();
            technicianPage.refreshTable();
        }

        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "TECHNICIAN_PAGE");
    }

    public void resetTechnicianPage() {
        technicianPage = null;
    }

    public void openEditPage(Report h) {
        editPage.setData(h);
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "EDIT_PAGE");
    }

    public MenuBar getMenuBar() {
        return menuBar;
    }

    public void refreshBtnLogInOut(){
        menuBar.refreshMenubar();
    } 



    private JLabel profile = new JLabel();

    public void updateUser() {
        Members user = CheckLogIn.getCurrentUser();

        if (user != null) {
            profile.setText(user.getName());
        } else {
            profile.setText("");
        }
    }
   

    public JLabel getProfile() {
        updatePageUser();
        return profile;
    }

    public void updatePageUser() {
        Members user = CheckLogIn.getCurrentUser();

        if (user != null) {
            profile.setText(user.getName());
            profile.setFont(new Font("Segoe UI", Font.BOLD, 14));
        } else {
            profile.setText("");
        }
    }
}
