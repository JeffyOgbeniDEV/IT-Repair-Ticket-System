package com.project.controllers;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Color;
import com.project.GUI;

public class PageController {   
    private JFrame frame;
    private JPanel rootPanel;
    private GUI gui;
    private Color background = new Color(245, 245, 245);
    private Color cardbackground = new Color(255, 255, 255);
    private Color Titlecolor = new Color(44, 44, 44);


    public PageController() {


        gui = new GUI(this);

        rootPanel = new JPanel(new CardLayout());
        rootPanel.add(gui, "MAIN_PAGE");
        

        JFrame frame = new JFrame();

        frame.setTitle("IT Repair Ticket System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1000,900);
        frame.setBackground(background);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
       
        frame.add(rootPanel);
        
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

    public void start() {
        frame.setVisible(true);
        showMainPage();
    } 
    public void showMainPage() {
        CardLayout layout = (CardLayout)(rootPanel.getLayout());
        layout.show(rootPanel, "MAIN_PAGE");
    }
    
}
