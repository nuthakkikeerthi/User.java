package models;

public class User {

    private String userId;
    private String name;
    private String username;
    private String password;
    private String role;

    public User(String userId, String name,
                String username, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public void setName(String name) { this.name = name; }
    public void setPassword(String password) { this.password = password; }
}