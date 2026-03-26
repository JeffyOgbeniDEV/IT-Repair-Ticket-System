package com.project.service;

import com.project.model.Members;
import com.project.repository.FetchMember;
public class UserService {
    public static Members authenticate(String username, String password) throws Exception {
        Members user = FetchMember.findByUsername(username);

        if (user == null) {
            throw new Exception("User not found");
        }

        if (!user.getPassword().equals(password)) {
            throw new Exception("Wrong password");
        }

        return user;
    }
}
