package com.project.view;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import com.project.controllers.PageController;

public class MenuBar extends JMenuBar {

    private PageController controller;

    public MenuBar(PageController controller) {
        this.controller = controller;
   
        JMenu mainMenu = new JMenu("Page");
        JMenuItem loginPage = new JMenuItem("Login Page");
        JMenuItem mainPage = new JMenuItem("Main Page");
        JMenuItem historyPage = new JMenuItem("History Page");

        mainMenu.add(loginPage);
        mainMenu.add(mainPage);
        mainMenu.add(historyPage);

        loginPage.addActionListener(e -> controller.showLoginPage());
        mainPage.addActionListener(e -> controller.showMainPage());
        historyPage.addActionListener(e -> controller.showHistoryPage());

        this.add(mainMenu);
    
    }

}
