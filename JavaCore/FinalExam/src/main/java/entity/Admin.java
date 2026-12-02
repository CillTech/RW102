package entity;

public class Admin extends User {
    public Admin() {
        super();
        this.setRole(User_Role.ADMIN);
    }

    public Admin(int id, String fullName, String email, String password) {
        super(id, fullName, email, password, User_Role.ADMIN);
    }
}