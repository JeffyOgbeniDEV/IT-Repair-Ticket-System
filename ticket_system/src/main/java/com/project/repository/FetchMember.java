package com.project.repository;

import com.project.model.Members;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FetchMember {

    private static String getFilePath() {
        String baseDir = System.getProperty("user.dir");
        if (!baseDir.endsWith("ticket_system")) {
            baseDir = baseDir + "/ticket_system";
        }
        return baseDir + "/src/main/resources/data/members.json";
    }

    public static List<Members> getAllMembers() {
        File file = new File(getFilePath());

        if (!file.exists()) {
            System.out.println("Error: ไม่พบไฟล์ที่ " + file.getAbsolutePath());
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<Members>>() {
            }.getType();
            List<Members> membersList = new Gson().fromJson(reader, listType);
            return membersList != null ? membersList : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("เกิดข้อผิดพลาดในการอ่านไฟล์ members.json: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static List<Members> getAllTechnicians() {
        return getAllMembers().stream()
                .filter(m -> "Technician".equalsIgnoreCase(m.getRole()))
                .collect(Collectors.toList());
    }

    public static List<Members> getTechniciansBySkill(String skill) {
        return getAllTechnicians().stream()
                .filter(m -> m.getSkill() != null && m.getSkill().equalsIgnoreCase(skill))
                .collect(Collectors.toList());
    }

    public static Members getMemberByID(String memberID) {
        for (Members m : getAllMembers()) {
            if (m.getMemberID().equals(memberID)) {
                return m;
            }
        }
        return null;
    }

    public static Members findByUsername(String username) {
        for (Members m : getAllMembers()) {
            if (m.getUsername().equals(username)) {
                return m;
            }
        }
        return null;
    }
}