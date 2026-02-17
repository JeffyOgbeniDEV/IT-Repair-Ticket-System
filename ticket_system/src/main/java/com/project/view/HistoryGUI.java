package com.project.view;

import com.project.controllers.FetchHistory;
import com.project.model.History;

import javax.swing.*;
import java.awt.*;

public class HistoryGUI extends JFrame {

    //create text
    private JTextField txtReportID;
    private JTextArea txtResult;


    public HistoryGUI() {
        
        setTitle("History Viewer");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Report ID:"));
        txtReportID = new JTextField(10);
        JButton btnSearch = new JButton("Search");

        top.add(txtReportID);
        top.add(btnSearch);

        txtResult = new JTextArea();
        txtResult.setEditable(false);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(txtResult), BorderLayout.CENTER);

        //btn onclick
        btnSearch.addActionListener(e -> searchHistory());


        //test create GUI for display all history

    showAllHistory();
        

    }

    private void searchHistory() {
        //ให้ text field รับค่า reportID มา แล้วไปค้นหา 
        String reportID = txtReportID.getText();
        History h = FetchHistory.getHistoryByReportID(reportID);

        if (h != null) {
            txtResult.setText(
                    "Equipment: " + h.getEquipmentName() + "\n" +
                    "Issue: " + h.getIssueReported()
            );
        } else {
            txtResult.setText("ไม่พบข้อมูล");
        }
    }

//method to show all history
private void showAllHistory() {
    //array list to string
    StringBuilder sb = new StringBuilder();
    JButton btnDelete = new JButton("Click to Delete");

    for (History h : FetchHistory.getAllHistory()) {
        sb.append("Report ID: ").append(h.getReportID()).append("\n");
        sb.append("Equipment: ").append(h.getEquipmentName()).append("\n");
        sb.append("Issue: ").append(h.getIssueReported()).append("\n");
        sb.append("-------------------------\n");
        btnDelete.addActionListener(e -> {
            //delete function here
            sb.setLength(0); //clear text area
            sb.append("Deleted Report ID: ").append(h.getReportID()).append("\n");
            txtResult.setText(sb.toString());
        });
    }

    txtResult.setText(sb.toString());
}

}
