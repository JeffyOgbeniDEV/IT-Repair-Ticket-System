package com.project.view;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.table.DefaultTableModel;
//import java.awt.event.MouseAdapter;

import com.project.model.History;
import com.project.controllers.PageController;
import com.project.controllers.FetchHistory;

public class TechnicianPage extends JPanel{

  
    private JTable table;
    private DefaultTableModel tableModel;
   

    public TechnicianPage(PageController controller, FetchHistory fetchHistory) {

        this.setBackground(controller.getBackground());
        this.setSize(900,800);
        this.setBackground(controller.getBackground());
        this.setLayout(new BorderLayout());

        String[] columns = { "Report ID","Date Report","IssueReport","Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        refreshTable();

    //    table.addMouseListener(new MouseAdapter() {
    //   });

        
    
        
       

        JButton acceptticket = new JButton("AcceptTicket");
        acceptticket.addActionListener(e -> {
            //change status to in progress
        });


        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel down = new JPanel(new GridLayout(1,1));
        add(down, BorderLayout.SOUTH);
        
        down.add(acceptticket);
       
        
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (History h : FetchHistory.getAllHistory()) {
            tableModel.addRow(new Object[] {
                h.getReportID(),
               // h.getDateReport(),
                h.getIssueReported(),
               // h.getStatus()
               h.getEquipmentName()
            });
        }

        
    }
}

