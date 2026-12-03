package com.olamide.domain;

public class Staff {
    private String name;
    private String username;
    private String password;
    private Role role;
    private boolean loggedIn;

    public Staff(String name, String username, String password, Role role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
        this.loggedIn = false;
    }

    public String getName() {
        return this.name;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public boolean hasRole(Role role) {
        if (this.role == role) {
            return true;
        }
        return false;
    }

    public boolean isLoggedIn() {
        return this.loggedIn;
    }

    public void login() {
        this.loggedIn = true;
    }

    public void logout() {
        this.loggedIn = false;
    }

    @Override
    public String toString() {
        return "Staff{name='" + name + "' username='" + username + "', role=" + role + "}";
    }

}
