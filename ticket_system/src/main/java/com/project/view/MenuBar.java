package com.project.view;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import com.project.controllers.PageController;

public class MenuBar extends JMenuBar {

 

    public MenuBar(PageController controller) {
    
   
        JMenu mainMenu = new JMenu("Page");
        JMenuItem loginPage = new JMenuItem("Login Page");
        JMenuItem mainPage = new JMenuItem("Main Page");
        JMenuItem historyPage = new JMenuItem("History Page");
        JMenuItem adminPage = new JMenuItem("Admin Page");

        mainMenu.add(loginPage);
        mainMenu.add(mainPage);
        mainMenu.add(historyPage);
        mainMenu.add(adminPage);

        loginPage.addActionListener(e -> controller.showLoginPage());
        mainPage.addActionListener(e -> controller.showMainPage());
        historyPage.addActionListener(e -> controller.showHistoryPage());
        adminPage.addActionListener(e -> controller.showAdminPage());

        this.add(mainMenu);
    
    }

}
