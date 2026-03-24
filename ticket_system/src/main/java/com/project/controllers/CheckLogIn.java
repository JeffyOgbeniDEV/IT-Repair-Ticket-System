package com.project.controllers;

import com.project.view.LoginPage;
import com.project.model.Members;
import com.project.service.UserService;

public class CheckLogIn {

    // รับ reference ของ view เอา parameter เป็น LoginPage
    private LoginPage view;

    private static Members currentUser ;

    public static void setCurrentUser(Members user) {
        currentUser = user;
    };

    public static Members getCurrentUser() {
        return currentUser;
    }

    public static void clear() {
        currentUser = null;
    }

    public static Members login(String username, String password) throws Exception {
        Members user = UserService.authenticate(username, password);
        setCurrentUser(user);
        return user;
    }



}
