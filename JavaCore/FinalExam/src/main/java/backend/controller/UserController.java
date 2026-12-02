package backend.controller;

import backend.service.IUserService;
import backend.service.impl.UserServiceImpl;
import entity.Admin;
import entity.User;

import java.util.List;

public class UserController {
    private final IUserService service = new UserServiceImpl();

    public List<User> layUserTheoProjectId(int projectId) {
        return service.layUserTheoProjectId(projectId);
    }

    public Admin loginAdmin(String email, String password) {
        return service.loginAdmin(email, password);
    }

    public boolean isEmailTonTai(String email) {
        return service.isEmailTonTai(email);
    }

    public boolean taoEmployeeMoi(String fullName, String email) {
        return service.taoEmployeeMoi(fullName, email);
    }

    public List<User> layTatCaUser() {
        return service.layTatCaUser();
    }
}