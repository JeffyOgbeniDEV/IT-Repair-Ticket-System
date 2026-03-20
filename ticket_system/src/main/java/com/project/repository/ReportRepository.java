package com.project.repository;

import com.project.model.Report;
import java.util.List;

public interface ReportRepository {
    List<Report> getAll();

    Report findById(String id);

    void save(Report report);

    void saveAll(List<Report> reports);

    void deleteById(String id);

    String generateNewId();
    public Report getHistoryByReportID(String reportID);

}