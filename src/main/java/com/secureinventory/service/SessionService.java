package com.secureinventory.service;

import com.secureinventory.model.User;

public final class SessionService {
    private static User currentUser;

    private SessionService() {}

    public static void login(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void logout() {
        currentUser = null;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }
}
