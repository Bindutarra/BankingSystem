package model;

public class User {

    private String username;
    private String password;
    private String role;

    public User(String username, String password, String role) {

        this.username = username;
        this.password = password;
        this.role = role;
    }

    public boolean validate(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    public String getRole() {
        return role;
    }
}