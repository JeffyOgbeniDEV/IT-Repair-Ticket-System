package com.project.controllers;

import com.project.model.*;
import com.project.view.InputGUI;
import com.project.view.HistoryGUI;
import com.project.view.MenuBar;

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
    private InputGUI gui;
    private HistoryGUI history;
    private Color background = new Color(245, 245, 245);
    private Color cardbackground = new Color(255, 255, 255);
    private Color Titlecolor = new Color(44, 44, 44);


    public PageController() {

      
        
       
        
        
        menuBar = new MenuBar(this);
        gui = new InputGUI(this);
        history = new HistoryGUI(this);

        rootPanel = new JPanel(new CardLayout());
        rootPanel.add(gui, "MAIN_PAGE");
        rootPanel.add(history, "HISTORY_PAGE");

        JFrame frame = new JFrame();
        
        frame.setTitle("IT Repair Ticket System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1000,900);
        frame.setBackground(background);
        frame.add(menuBar);
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        

        frame.add(rootPanel);
        
    }

    public void start() {
        frame.setVisible(true);
        showMainPage();
    } 

    public Color getBackground() {
        return background;
    }   
    public Color getCardBackground() {
        return cardbackground;
    }
    public Color getTitleColor() {
        return Titlecolor;
    }
    
    public void showMainPage() {
        CardLayout layout = (CardLayout)(rootPanel.getLayout());
        layout.show(rootPanel, "MAIN_PAGE");
    }
    public void showHistoryPage() {
        CardLayout layout = (CardLayout)(rootPanel.getLayout());
        layout.show(rootPanel, "HISTORY_PAGE");
    }

    public void updateItemComboBox(String category, JComboBox<String> problemDropdown) {
        if (category == null || "-------Select------".equals(category)) {
            problemDropdown.setModel(new DefaultComboBoxModel<>(new String[] {"-- Select problem --"}));
            return;
        }
        String[] items;
        switch (category) {
            case "Laptop": items = Option.getLaptopProblems(); break;
            case "Desktop": items = Option.getDesktopProblems(); break;
            case "Printer": items = Option.getPrinterProblems(); break;
            case "Monitor": items = Option.getMonitorProblems(); break;
            default: items = new String[0]; break;
        }
        problemDropdown.setModel(new DefaultComboBoxModel<>(items));
    }
    
}
