package model;

public class Actor {

    private String fullName;
    private String role;

    public Actor(String fullName, String role) {
        this.fullName = fullName;
        this.role = role;
    }

    public Actor() {}

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

        public void setRole(String role) {
            this.role = role;
        }
}