package com.project.view;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import com.project.controllers.PageController;

public class MenuBar extends JMenuBar {

 

    public MenuBar(PageController controller) {
        
        //temporary menu bar for testing page navigation
        
   
        JMenu mainMenu = new JMenu("Page");
        JMenuItem loginPage = new JMenuItem("Login Page");
        JMenuItem mainPage = new JMenuItem("Main Page");
        JMenuItem historyPage = new JMenuItem("History Page");
        JMenuItem adminPage = new JMenuItem("Admin Page");
        JMenuItem technicianPage = new JMenuItem("Technician Page");

        mainMenu.add(loginPage);
        mainMenu.add(mainPage);
        mainMenu.add(historyPage);
        mainMenu.add(adminPage);
        mainMenu.add(technicianPage);

        loginPage.addActionListener(e -> controller.showLoginPage());
        mainPage.addActionListener(e -> controller.showMainPage());
        historyPage.addActionListener(e -> controller.showHistoryPage());
        adminPage.addActionListener(e -> controller.showAdminPage());
        technicianPage.addActionListener(e -> controller.showTechnicianPage("004"));

        this.add(mainMenu);
    
    }

}
