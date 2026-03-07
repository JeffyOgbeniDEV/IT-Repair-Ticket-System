package com.project.controllers;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.project.model.IssueCategory;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class FetchIssueType {

    public static List<IssueCategory> getIssueTypes() {

        try {

            InputStream input = FetchIssueType.class
                    .getClassLoader()
                    .getResourceAsStream("data/issue.json");

            if (input == null) {
                System.out.println("issue.json NOT FOUND");
                return null;
            }

            InputStreamReader reader = new InputStreamReader(input);

            Gson gson = new Gson();

            Type listType = new TypeToken<List<IssueCategory>>() {}.getType();

            return gson.fromJson(reader, listType);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}