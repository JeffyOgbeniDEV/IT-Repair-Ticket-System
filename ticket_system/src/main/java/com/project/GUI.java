package com.project;
import javax.swing.JFrame;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;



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


        
        //Title
        JLabel Title = new JLabel("IT Help Desk");
        Title.setForeground(Titlecolor);
        Title.setBackground(background);
        Title.setOpaque(true);
        Title.setFont(new Font("Segoe UI", Font.BOLD, 60));
        Title.setBounds(200, 25, 500, 50);
        Title.setBorder(new EmptyBorder(60,0,20,0));
        Title.setHorizontalAlignment(JLabel.CENTER);
        Title.setVerticalAlignment(JLabel.TOP);

        frame.add(Title);
        //Title

        JPanel Top = new JPanel();
        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        JPanel Bottom = new JPanel();
        JPanel Left = new JPanel();
        JPanel Right = new JPanel();

        Top.setBackground(background);
        Center.setBackground(cardbackground);
        Bottom.setBackground(background);
        Left.setBackground(background);
        Right.setBackground(background);

        Top.add(Title);

        frame.add(Top, BorderLayout.NORTH);
        frame.add(Bottom, BorderLayout.SOUTH);
        frame.add(Left, BorderLayout.WEST);
        frame.add(Right, BorderLayout.EAST);
        frame.add(Center, BorderLayout.CENTER);

        Left.setPreferredSize(new Dimension(300,100));
        Right.setPreferredSize(new Dimension(300,100));       
        Bottom.setPreferredSize(new Dimension(800,100));   

        Center.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        //Center Panel Components
        JLabel Name = new JLabel("Name");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea nameInput = new JTextArea();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setLineWrap(true);
        nameInput.setWrapStyleWord(true);
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        nameInput.setPreferredSize(new Dimension(150, 25));
        

        JLabel Hardware = new JLabel("Hardware");  // dropdown menu
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel Problom = new JLabel("Problem"); //dropdown menu depending on hardware
        Problom.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel Deadline = new JLabel("Deadline"); //date picker
        Deadline.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        
        JLabel Description = new JLabel("Detail");
        Description.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea TDescription = new JTextArea(); //text area
        TDescription.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        TDescription.setLineWrap(true);
        TDescription.setWrapStyleWord(true);
        TDescription.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        TDescription.setPreferredSize(new Dimension(150, 25));

        Center.add(Name);
        Center.add(nameInput);
        Center.add(Hardware);
        Center.add(Problom);
        Center.add(Deadline);
        Center.add(Description);
        Center.add(TDescription);
        


        

    }
}

