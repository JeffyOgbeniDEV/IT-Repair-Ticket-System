package com.project.view;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Dimension;

import com.project.model.History;
import com.project.repository.AddNewReport;
import com.project.controllers.PageController;
import com.project.controllers.FetchHistory;

public class AdminPage extends JPanel{

  
    private JTable table;
    private DefaultTableModel tableModel;
    private AddNewReport save = new AddNewReport();
   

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
        inProcess.setPreferredSize(new Dimension(150, 35));
        inProcess.addActionListener(e -> {
            updateSelectedStatus("In process");
            saveStatus();
        });

        JButton notresolved = new JButton("Not Resolved");
        notresolved.setBackground(controller.getTitleColor());
        notresolved.setForeground(Color.RED);
        notresolved.setPreferredSize(new Dimension(150, 35));
        notresolved.addActionListener(e -> {
            updateSelectedStatus("Not Resolved");
            saveStatus();
        });

        JButton resolved = new JButton("Resolved");
        resolved.setBackground(controller.getTitleColor());
        resolved.setForeground(Color.GREEN);
        resolved.setPreferredSize(new Dimension(150, 35));
        resolved.addActionListener(e -> {
            updateSelectedStatus("Resolved");
            saveStatus();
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
        table.revalidate();
        table.repaint();
    }

    private void updateSelectedStatus(String status) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a ticket first.");
            return;
        }
        tableModel.setValueAt(status, selectedRow, 6);
    }

     private void saveStatus(){
        
        String status = tableModel.getValueAt(table.getSelectedRow(), 6).toString();

        boolean updated = save.updateStatusOnly(
            tableModel.getValueAt(table.getSelectedRow(), 0).toString(),
            status
        );
        if (updated) {
            JOptionPane.showMessageDialog(this, "Report Status updated successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }   
        else {
            JOptionPane.showMessageDialog(this, "Report ID not found in history file.", "Not Found",
                    JOptionPane.WARNING_MESSAGE);
                         
        }
    }
}

     


