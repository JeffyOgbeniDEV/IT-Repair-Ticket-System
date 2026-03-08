    package com.project.controllers;

    import com.project.model.*;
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
        private AdminPage adminPage;
        private EditHistory editHistory;
        private TechnicianPage technicianPage;
        private Color background = new Color(245, 245, 245);
        private Color cardbackground = new Color(255, 255, 255);
        private Color Titlecolor = new Color(44, 44, 44);


        public PageController() { 
            
            menuBar = new MenuBar(this);
            loginPage = new LoginPage(this);
            inputGUI = new InputGUI(this);
            history = new HistoryGUI(this);
            editHistory = new EditHistory(this);

            adminPage = new AdminPage(this, new FetchHistory());
            technicianPage = new TechnicianPage(this, new FetchHistory(), "");

            rootPanel = new JPanel(new CardLayout());

            
            rootPanel.add(loginPage, "LOGIN_PAGE");
            rootPanel.add(inputGUI, "MAIN_PAGE");
            rootPanel.add(history, "HISTORY_PAGE");
            rootPanel.add(technicianPage, "TECHNICIAN_PAGE");
            rootPanel.add(adminPage, "ADMIN_PAGE");
            rootPanel.add(editHistory, "EDIT_HISTORY_PAGE");
            frame = new JFrame();   
            
            frame.setTitle("IT Repair Ticket System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(true);
            frame.setSize(1000,900);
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
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            layout.show(rootPanel, "LOGIN_PAGE");
        }
        
        public void showMainPage() {
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            layout.show(rootPanel, "MAIN_PAGE");
        }
        public void showHistoryPage() {
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            layout.show(rootPanel, "HISTORY_PAGE");
        }

        public void showAdminPage() {
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            layout.show(rootPanel, "ADMIN_PAGE");
        }
        public void showTechnicianPage(String technicianID) {
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            technicianPage.setTechnicianID(technicianID);
            layout.show(rootPanel, "TECHNICIAN_PAGE");
        }

        public void showEditHistory(String reportID, String equipmentName, String issueReported) {
            CardLayout layout = (CardLayout)(rootPanel.getLayout());
            layout.show(rootPanel, "EDIT_HISTORY_PAGE");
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

        public void submitTicket(String hardware, String problem, String deadline, String description) {

        //create a new Ticket object and save it to the database
        }

        public void Login(String username, String password) {
            // Implement login logic here
            // After successful login, you can show the main page or history page
            showMainPage();
        }
        
    }
