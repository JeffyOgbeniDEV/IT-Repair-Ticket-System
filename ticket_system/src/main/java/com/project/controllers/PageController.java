package com.project.controllers;

import com.project.model.*;
import com.project.repository.FetchHistory;
import com.project.view.*;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Color;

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
        technicianPage = new TechnicianPage(this);

        rootPanel = new JPanel(new CardLayout());

        rootPanel.add(loginPage, "LOGIN_PAGE");
        rootPanel.add(inputGUI, "MAIN_PAGE");
        rootPanel.add(history, "HISTORY_PAGE");
        rootPanel.add(technicianPage, "TECHNICIAN_PAGE");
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
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "MAIN_PAGE");
    }

    public void showHistoryPage() {
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "HISTORY_PAGE");
        rootPanel.revalidate();
        rootPanel.repaint();
    }

    public void showTechnicianPage() {
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "TECHNICIAN_PAGE");
    }

    public void openEditPage(History h) {
        editPage.setData(h); // 🔥 ส่ง object ไป
        CardLayout layout = (CardLayout) (rootPanel.getLayout());
        layout.show(rootPanel, "EDIT_PAGE");
    }

    public void changeStatus(String reportID, String newStatus) {
        
    }

    public void Login(String username, String password) {
        // Implement login logic here
        // After successful login, you can show the main page or history page
        showMainPage();
    }

}
