package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Manager extends User{
    private int expInYear;
    private int projectId;

    public Manager() {
        super();
        this.setRole(User_Role.MANAGER);
    }

    public Manager(int id, String fullName, String email, String password, int expInYear, int projectId) {
        super(id, fullName, email, password, User_Role.MANAGER);
        this.expInYear = expInYear;
        this.projectId = projectId;
    }

}
