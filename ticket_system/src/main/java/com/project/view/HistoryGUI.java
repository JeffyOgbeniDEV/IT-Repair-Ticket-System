package com.project.view;

import com.project.controllers.FetchHistory;
import com.project.controllers.PageController;
import com.project.model.History;


import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class HistoryGUI extends JPanel {

    //create text
    private JTextField txtReportID;
    private JTable table;
    private DefaultTableModel tableModel;



    public HistoryGUI(PageController controller) {
        setLayout(new BorderLayout());
  

        JPanel top = new JPanel(new FlowLayout());
        top.add(new JLabel("Report ID:"));
        txtReportID = new JTextField(10);
        JButton btnSearch = new JButton("Search");
        JButton btnShowAll = new JButton("Show All");

        top.add(txtReportID);
        top.add(btnSearch);
        top.add(btnShowAll);

        String[] columns = { "Report ID", "Equipment", "Issue Report"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int selectedRow = table.getSelectedRow();
                    if (selectedRow != -1) {
                         String reportID = (String) tableModel.getValueAt(selectedRow, 0);
                         String equipmentName = (String) tableModel.getValueAt(selectedRow, 1);
                         String issueReported = (String) tableModel.getValueAt(selectedRow, 2);
                        controller.showEditHistory(reportID, equipmentName, issueReported);
                    }
                }
            }
        });

        //btn onclick
        btnSearch.addActionListener(e -> searchHistory());
        btnShowAll.addActionListener(e -> showAllHistory());
        
        //test create GUI for display all history

    showAllHistory();
        

    }

    private void searchHistory() {
        //ให้ text field รับค่า reportID มา แล้วไปค้นหา 
        String reportID = txtReportID.getText().trim();
        History h = FetchHistory.getHistoryByReportID(reportID);

        tableModel.setRowCount(0);
        if (h != null) {
            tableModel.addRow(new Object[] {
                    h.getReportID(),
                    h.getEquipmentName(),
                    h.getIssueReported(),
                   
            });
        } else {
            JOptionPane.showMessageDialog(this, "ไม่พบข้อมูล");
        }
    }

//method to show all history
private void showAllHistory() {
    tableModel.setRowCount(0);
    List<History> allHistory = FetchHistory.getAllHistory();
    for (History h : allHistory) {
        tableModel.addRow(new Object[] {
                h.getReportID(),
                h.getEquipmentName(),
                h.getIssueReported(),
        });
    }
}

    private void updateSelectedStatus(String status) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a ticket first.");
            return;
        }
    }


}
