package com.secureinventory.service;

import java.sql.SQLException;
import java.util.Optional;

import com.secureinventory.dao.UserDao;
import com.secureinventory.model.User;

public class AuthService {

    private final UserDao userDao = new UserDao();

    public boolean login(String username, String password) throws SQLException {

        Optional<User> userOptional = userDao.findByUsername(username);

        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();

        // TEMP LOGIN
        if (username.equals("admin")
                && password.equals("admin123")) {
            SessionService.login(user);
            return true;
        }

        return false;
    }
}
