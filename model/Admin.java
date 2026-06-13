package model;

public class Admin extends User {
    private String adminCode;

    public Admin(String userId, String name, String email,
                 String password, String adminCode) {
        super(userId, name, email, password);
        this.adminCode = adminCode;
    }

    @Override
    public String getRole() { return "Admin"; }

    public String getAdminCode() { return adminCode; }
}
