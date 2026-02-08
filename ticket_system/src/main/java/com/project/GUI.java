package com.project;
import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JButton;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;





public class GUI{
    public GUI() {

        String[] hardwareOptions = {"-------Select------","Laptop", "Desktop", "Printer", "Monitor",};
        String[] laptopProblems = {"Won't turn on", "Slow performance", "Overheating", "Battery issues"};
        String[] desktopProblems = {"No display", "Frequent crashes", "Peripheral not working", "Power supply issues"};
        String[] printerProblems = {"Paper jam", "Low ink", "Connectivity issues", "Poor print quality"};
        String[] monitorProblems = {"No display", "Flickering screen", "Color distortion", "Dead pixels"};
    

        Color background = new Color(245, 245, 245);
        Color cardbackground = new Color(255, 255, 255);
        Color Titlecolor = new Color(44, 44, 44);

        JFrame frame = new JFrame();

        frame.setTitle("IT Repair Ticket System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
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


        //Panels
        JPanel Top = new JPanel();
        JPanel Center = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 12));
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

        Center.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        //Panels

        //Center Panel Components
        JLabel Name = new JLabel("Name               ");
        Name.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextArea nameInput = new JTextArea();
        nameInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameInput.setLineWrap(true);
        nameInput.setWrapStyleWord(true);
        nameInput.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        nameInput.setPreferredSize(new Dimension(150, 25));
        
        //Dropdown menu for hardware
        JLabel Hardware = new JLabel("Hardware           "); 
        Hardware.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JComboBox<String> hardwareDropdown = new JComboBox<>(hardwareOptions);
        hardwareDropdown.setPreferredSize(new Dimension(150, 30));
        hardwareDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        hardwareDropdown.setBackground(cardbackground);

        //Button to pick problems
        JButton pickButton = new JButton("Pick");
        pickButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        pickButton.setPreferredSize(new Dimension(50, 30));
        pickButton.setBackground(new Color(144, 238, 144));
        pickButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1,true));
        
        //dropdown menu depending on hardware
        JComboBox<String> problemDropdown = new JComboBox<>();
        problemDropdown.setPreferredSize(new Dimension(150, 30));
        problemDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        problemDropdown.setBackground(cardbackground);

        pickButton.addActionListener(e -> {
            // Clear existing items
            // Update problemDropdown based on selected hardware
            problemDropdown.removeAllItems();
            if(hardwareDropdown.getSelectedItem() == "Laptop"){
                for(String problem : laptopProblems){
                    problemDropdown.addItem(problem);
                }
            } else if (hardwareDropdown.getSelectedItem() == "Desktop"){
                for(String problem : desktopProblems){
                    problemDropdown.addItem(problem);
                }
            } else if (hardwareDropdown.getSelectedItem() == "Printer"){
                for(String problem : printerProblems){
                    problemDropdown.addItem(problem);
                }
            } else if (hardwareDropdown.getSelectedItem() == "Monitor"){
                for(String problem : monitorProblems){
                    problemDropdown.addItem(problem);
                }
            }
        });
        
        

        JLabel Problom = new JLabel("Problem            "); //dropdown menu depending on hardware
        Problom.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        

        if(hardwareDropdown.getSelectedItem() == "Laptop"){
            for(String problem : laptopProblems){
                problemDropdown.addItem(problem);
            }
        } else if (hardwareDropdown.getSelectedItem() == "Desktop"){
            for(String problem : desktopProblems){
                problemDropdown.addItem(problem);
            }
        } else if (hardwareDropdown.getSelectedItem() == "Printer"){
            for(String problem : printerProblems){
                problemDropdown.addItem(problem);
            }
        } else if (hardwareDropdown.getSelectedItem() == "Monitor"){
            for(String problem : monitorProblems){
                problemDropdown.addItem(problem);
            }
        }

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
        

        Center.add(Name);
        Center.add(nameInput);
        Center.add(Hardware);
        Center.add(hardwareDropdown);
        Center.add(pickButton);
        Center.add(Problom);
        Center.add(problemDropdown);
        Center.add(Deadline);
        Center.add(deadlineInput);
        Center.add(Description);
        Center.add(TDescription);
        Center.add(submitButton);

        Center.revalidate();
        Center.repaint();
        


        

    }
}

