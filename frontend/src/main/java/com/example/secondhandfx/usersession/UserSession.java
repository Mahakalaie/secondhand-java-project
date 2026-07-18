package com.example.secondhandfx.usersession;

public class UserSession {

    private static Integer userId;
    private static String username;
    private static String role;
    private static String token;

    public static void login(Integer userId, String username, String role, String token) {
        UserSession.userId = userId;
        UserSession.username = username;
        UserSession.role = role;
        UserSession.token = token;
    }

    public static void logout() {
        userId = null;
        username = null;
        role = null;
        token = null;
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

    public static boolean isLoggedIn() {
        return token != null;
    }

    public static boolean isAdmin() {
        return role != null && role.equals("ADMIN");
    }
}