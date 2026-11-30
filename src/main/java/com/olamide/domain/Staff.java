package main.java.com.olamide.domain;

public class Staff {
    private String name;
    private String username;
    private String password;
    private Role role;

    public Staff(String name, String username, String password, Role role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean checkPassword(String password) {
        return this.password == password;
    }

    public boolean hasRole(Role role) {
        if (this.role == role) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Staff{name='" + name + "' username='" + username + "', role=" + role + "}";
    }

}
