package com.project.controllers;

import com.project.model.Members;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;


public class FetchMember {
     public static List<Member> getAllMembers() {
        InputStream is = FetchMember.class
                .getClassLoader()
                .getResourceAsStream("data/members.json");

        Type listType = new TypeToken<List<Member>>(){}.getType();
        return new Gson().fromJson(new InputStreamReader(is), listType);
        }



}
