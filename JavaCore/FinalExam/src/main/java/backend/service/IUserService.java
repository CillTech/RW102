package backend.service;

import entity.Admin;
import entity.User;
import java.util.List;

public interface IUserService {
    List<User> layUserTheoProjectId(int projectId);
    Admin loginAdmin(String email, String password);
    boolean isEmailTonTai(String email);
    boolean taoEmployeeMoi(String fullName, String email);
    List<User> layTatCaUser();
}