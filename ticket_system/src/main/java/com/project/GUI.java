package com.project;
import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;

import com.project.controllers.PageController;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;

import java.awt.BorderLayout;
import java.awt.FlowLayout;





public class GUI extends JPanel {

    private static final String[] HARDWARE_OPTIONS = {"--------Select-------","Laptop", "Desktop", "Printer", "Monitor"};
    private static final String[] LAPTOP_PROBLEMS = {"Won't turn on", "Slow performance", "Overheating", "Battery issues"};
    private static final String[] DESKTOP_PROBLEMS = {"No display", "Frequent crashes", "Peripheral not working", "Power supply issues"};
    private static final String[] PRINTER_PROBLEMS = {"Paper jam", "Low ink", "Connectivity issues", "Poor print quality"};
    private static final String[] MONITOR_PROBLEMS = {"No display", "Flickering screen", "Color distortion", "Dead pixels"};
    private PageController controller;

    public GUI(PageController controller) {
        this.controller = controller;
        this.setBackground(controller.getBackground());
        this.setSize(900,800);
        this.setBackground(controller.getBackground());
        this.setLayout(new BorderLayout());

        
        //Title
        JLabel Title = new JLabel("IT Help Desk", JLabel.CENTER);
        Title.setForeground(controller.getTitleColor());
        Title.setBackground(controller.getBackground());
        Title.setOpaque(true);
        Title.setFont(new Font("Segoe UI", Font.BOLD, 60));
        Title.setBounds(200, 25, 500, 50);
        Title.setBorder(new EmptyBorder(100,0,10,0));
        Title.setHorizontalAlignment(JLabel.CENTER);
        //Title





        JPanel Top = new JPanel();//for title
        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 12));//in center
        JPanel Bottom = new JPanel();
      
        Top.setBackground(controller.getBackground());
        Center.setBackground(controller.getCardBackground());
        Bottom.setBackground(controller.getBackground());

        Top.add(Title, BorderLayout.SOUTH);
        this.add(Top, BorderLayout.NORTH);
        this.add(Bottom, BorderLayout.SOUTH);
        
        Bottom.setPreferredSize(new Dimension(900, 100));
        //Locked Center Panel Size and position
        Dimension d = new Dimension(285, 525);
        Center.setPreferredSize(d);
        Center.setMaximumSize(d);
        Center.setMinimumSize(d);

        Box box = new Box(BoxLayout.Y_AXIS);
        box.add(Box.createVerticalGlue());
        box.add(Center);
        box.add(Box.createVerticalGlue());

        this.add(box);
        Center.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        //Locked Center Panel Size and position

    
        //Center Box Components
        JLabel Name = new JLabel("Name               ");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea nameInput = new JTextArea();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setLineWrap(true);
        nameInput.setWrapStyleWord(true);
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        nameInput.setPreferredSize(new Dimension(160, 25));
        
        //Dropdown menu for hardware
        JLabel Hardware = new JLabel("Hardware           "); 
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JComboBox<String> hardwareDropdown = new JComboBox<>(HARDWARE_OPTIONS);
        hardwareDropdown.setPreferredSize(new Dimension(170, 30));
        hardwareDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        hardwareDropdown.setBackground(controller.getCardBackground());


        
        //dropdown menu depending on hardware
        JComboBox<String> problemDropdown = new JComboBox<>();
        problemDropdown.setPreferredSize(new Dimension(170, 30));
        problemDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        problemDropdown.setBackground(controller.getCardBackground());
        

        hardwareDropdown.addActionListener(e -> updateItemComboBox(

            (String) hardwareDropdown.getSelectedItem(), problemDropdown
        ));

        updateItemComboBox((String) hardwareDropdown.getSelectedItem(), problemDropdown);



        
        

        JLabel Problom = new JLabel("Problem            "); //dropdown menu depending on hardware
        Problom.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        

        //Deadline picker
        JLabel Deadline = new JLabel("Deadline              "); //date picker
        Deadline.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JTextArea deadlineInput = new JTextArea("DD/MM/YYYY");
        deadlineInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        deadlineInput.setLineWrap(true);
        deadlineInput.setWrapStyleWord(true);   
        deadlineInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        deadlineInput.setPreferredSize(new Dimension(135,25));

        
        JLabel Description = new JLabel("Extra Details    ");
        Description.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea TDescription = new JTextArea(); //text area
        TDescription.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        TDescription.setLineWrap(true);
        TDescription.setWrapStyleWord(true);
        TDescription.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        TDescription.setPreferredSize(new Dimension(234, 70));

        JButton submitButton = new JButton("Submit Ticket");
        submitButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        submitButton.setPreferredSize(new Dimension(234, 35));
        submitButton.setBackground(new Color(0, 0, 0));
        submitButton.setForeground(new Color(255, 255, 255));
        submitButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1,true));
        //Center Box Components
        
        //center add components
        Center.add(Name);
        Center.add(nameInput);
        Center.add(Hardware);
        Center.add(hardwareDropdown);
        Center.add(Problom);
        Center.add(problemDropdown);
        Center.add(Deadline);
        Center.add(deadlineInput);
        Center.add(Description);
        Center.add(TDescription);
        Center.add(submitButton);

        Center.revalidate();
        Center.repaint();
        //center add components
        


        

    }

    private void updateItemComboBox(String category, JComboBox<String> problemDropdown) {
        if (category == null || "-------Select------".equals(category)) {
            problemDropdown.setModel(new DefaultComboBoxModel<>(new String[] {"-- Select problem --"}));
            return;
        }
        String[] items;
        switch (category) {
            case "Laptop": items = LAPTOP_PROBLEMS; break;
            case "Desktop": items = DESKTOP_PROBLEMS; break;
            case "Printer": items = PRINTER_PROBLEMS; break;
            case "Monitor": items = MONITOR_PROBLEMS; break;
            default: items = new String[0]; break;
        }
        problemDropdown.setModel(new DefaultComboBoxModel<>(items));
    }
}

