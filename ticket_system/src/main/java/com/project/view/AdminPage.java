package com.project.view;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Color;

import com.project.model.History;
import com.project.controllers.PageController;
import com.project.controllers.FetchHistory;

public class AdminPage extends JPanel{

  
    private JTable table;
    private DefaultTableModel tableModel;
   

    public AdminPage(PageController controller, FetchHistory fetchHistory) {

        this.setBackground(controller.getBackground());
        this.setSize(900,800);
        this.setBackground(controller.getBackground());
        this.setLayout(new BorderLayout());

        String[] columns = { "Report ID", "Reporter", "Date Report", "Equipment", "Issue Report", "Technician ID", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        refreshTable();



        JButton inProcess = new JButton("In Process");
        inProcess.setBackground(controller.getTitleColor());
        inProcess.setForeground(Color.ORANGE);
        inProcess.addActionListener(e -> {
            updateSelectedStatus("In process");
        });

        JButton notresolved = new JButton("Not Resolved");
        notresolved.setBackground(controller.getTitleColor());
        notresolved.setForeground(Color.RED);
        notresolved.addActionListener(e -> {
            updateSelectedStatus("Not Resolved");
        });

        JButton resolved = new JButton("Resolved");
        resolved.setBackground(controller.getTitleColor());
        resolved.setForeground(Color.GREEN);
        resolved.addActionListener(e -> {
            updateSelectedStatus("Resolved");
        });


        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel down = new JPanel(new GridLayout(1,3));
        add(down, BorderLayout.SOUTH);

        
        down.add(inProcess);
        down.add(notresolved);
        down.add(resolved);
       
        
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (History h : FetchHistory.getAllHistory()) {
            tableModel.addRow(new Object[] {
                h.getReportID(),
                h.getReporterName(),
                h.getReportedDate(),
                h.getEquipmentName(),
                h.getIssueReported(),
                h.getTechnicianID(),
                h.getStatus()
            });
        }
    
  
}

    private void updateSelectedStatus(String status) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a ticket first.");
            return;
        }

        tableModel.setValueAt(status, selectedRow, 6);
    }
}

