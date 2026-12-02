package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Employee extends User{
    private Integer projectId;
    private String proSkill;

    public Employee() {
        super();
        this.setRole(User_Role.EMPLOYEE);
    }

    public Employee(int id, String fullName, String email, String password, Integer projectId, String proSkill) {
        super(id, fullName, email, password, User_Role.EMPLOYEE);
        this.projectId = projectId;
        this.proSkill = proSkill;
    }
}
