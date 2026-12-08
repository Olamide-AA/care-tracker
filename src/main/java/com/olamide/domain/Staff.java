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

    void login() {
        this.loggedIn = true;
    }

    void logout() {
        this.loggedIn = false;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((username == null) ? 0 : username.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Staff other = (Staff) obj;
        if (username == null) {
            if (other.username != null)
                return false;
        } else if (!username.equals(other.username))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Staff{name='" + name + "' username='" + username + "', role=" + role + "}";
    }

}
