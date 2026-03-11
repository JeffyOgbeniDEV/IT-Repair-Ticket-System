package com.project.view;

import com.project.controllers.FetchHistory;
import com.project.controllers.PageController;
import com.project.model.History;
import com.project.model.Report;
import com.project.repository.AddNewReport;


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
        JButton btnDelete = new JButton("Delete");

        top.add(txtReportID);
        top.add(btnSearch);
        top.add(btnShowAll);
        top.add(btnDelete);

        String[] columns = { "Report ID", "Equipment ID", "Equipment Name", "Issue Report"};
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
                        String reportID = tableModel.getValueAt(selectedRow, 0).toString();
                        controller.showEditHistory(reportID);
                    }
                }
            }
        });

        //btn onclick
        btnSearch.addActionListener(e -> searchHistory());
        btnShowAll.addActionListener(e -> refreshTable());
        btnDelete.addActionListener(e -> DeleteHistory());

    refreshTable();
    
    }

    private void searchHistory() {
        //ให้ text field รับค่า reportID มา แล้วไปค้นหา 
        String reportID = txtReportID.getText().trim();
        History h = FetchHistory.getHistoryByReportID(reportID);

        tableModel.setRowCount(0);
        if (h != null) {
            tableModel.addRow(new Object[] {
                    h.getReportID(),
                    h.getEquipmentID(),
                    h.getEquipmentName(),
                    h.getIssueReported(),
                   
            });
        } else {
            JOptionPane.showMessageDialog(this, "ไม่พบข้อมูล");
        }
    }

    private void DeleteHistory() {
        String reportID = txtReportID.getText().trim();
        boolean success = AddNewReport.deleteReport(reportID);
        if (success) {
            JOptionPane.showMessageDialog(this, "Delete Report ID: " + reportID + " Success");
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "  Delete Report ID: " + reportID + " Failed. Report ID not found.");
        }
    }



    public void refreshTable() {
    tableModel.setRowCount(0);
    List<Report> updatedList = AddNewReport.getExistingReports();
    for (Report report : updatedList) {
        tableModel.addRow(new Object[]{
            report.getReportID(),
            report.getEquipmentID(),
            report.getEquipmentName(),
            report.getIssueReported(),
            report.getIssueID()
        });
    }
    table.revalidate();
    table.repaint();
}


}
