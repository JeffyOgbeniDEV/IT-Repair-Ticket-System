package com.project;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import javax.swing.JLabel;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;

public class GUI{
    public GUI() {

        Color background = new Color(245, 245, 245);
        Color cardbackground = new Color(255, 255, 255);
        Color Titlecolor = new Color(44, 44, 44);

        JFrame frame = new JFrame();

        frame.setTitle("IT Repair Ticket System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(900,800);
        frame.setVisible(true);
        frame.getContentPane().setBackground(background);

        JPanel Cpanel = new Cpanel(1);
        JPanel Lpanel = new JPanel();
        JPanel Rpanel = new JPanel();
        JPanel Tpanel = new JPanel();
        JPanel Bpanel = new JPanel();

        Cpanel.setBackground(cardbackground);
        Lpanel.setBackground(background);
        Rpanel.setBackground(background);
        Tpanel.setBackground(background);
        Bpanel.setBackground(background);

        
        Lpanel.setPreferredSize(new Dimension(280,100));
        Rpanel.setPreferredSize(new Dimension(280,100));       
        Tpanel.setPreferredSize(new Dimension(800,100));
        Bpanel.setPreferredSize(new Dimension(800,100));   

        frame.add(Cpanel,BorderLayout.CENTER);
        frame.add(Lpanel,BorderLayout.WEST);
        frame.add(Rpanel,BorderLayout.EAST);
        frame.add(Tpanel,BorderLayout.NORTH);
        frame.add(Bpanel,BorderLayout.SOUTH);

        JLabel Title = new JLabel("IT Repair Ticket System");
        Title.setForeground(Titlecolor);
        Title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        Tpanel.add(Title,BorderLayout.SOUTH);
    }

    // Custom JPanel with rounded corners
    private static class Cpanel extends JPanel {

        public Cpanel(int thickness) {
            Border border = BorderFactory.createLineBorder(Color.LIGHT_GRAY,thickness,true);
            setBorder(border);
        }
    }
}
