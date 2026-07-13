package com.example.secondhandfx.usersession;

public class UserSession {

    private static Integer userId;
    private static String username;
    private static String role;
    private static String token;

    public static void login(Integer newUserId, String newUsername, String newRole, String newToken) {
        userId = newUserId;
        username = newUsername;
        role = newRole;
        token = newToken;
    }

    public static void logout() {
        userId = null;
        username = null;
        role = null;
        token = null;
    }

    public static boolean isLoggedIn() {
        return userId != null;
    }

    public static Integer getUserId() {
        return userId;
    }

    public static String getUsername() {
        return username;
    }

    public static String getRole() {
        return role;
    }

    public static String getToken() {
        return token;
    }

    public static boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}