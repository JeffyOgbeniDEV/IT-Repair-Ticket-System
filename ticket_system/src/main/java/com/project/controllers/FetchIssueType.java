package com.project.controllers;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import com.project.model.Issue;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;


public class FetchIssueType {

    public static List<Issue> getAllIssueType() {

        InputStream is = FetchIssueType.class
                .getClassLoader()
                .getResourceAsStream("data/issue.json");

        Type listType = new TypeToken<List<Issue>>(){}.getType();

        return new Gson().fromJson(new InputStreamReader(is), listType);
    }
}