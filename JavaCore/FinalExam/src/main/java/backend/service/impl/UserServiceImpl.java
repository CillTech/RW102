package backend.service.impl;

import backend.repository.IUserRepository;
import backend.repository.impl.UserRepositoryImpl;
import backend.service.IUserService;
import entity.Admin;
import entity.User;

import java.util.List;

public class UserServiceImpl implements IUserService {
    private final IUserRepository repository = new UserRepositoryImpl();

    @Override
    public List<User> layUserTheoProjectId(int projectId) {
        return repository.layUserTheoProjectId(projectId);
    }

    @Override
    public Admin loginAdmin(String email, String password) {
        return repository.loginAdmin(email, password);
    }

    @Override
    public boolean isEmailTonTai(String email) {
        return repository.isEmailTonTai(email);
    }

    @Override
    public boolean taoEmployeeMoi(String fullName, String email) {
        return repository.taoEmployeeMoi(fullName, email);
    }

    @Override
    public List<User> layTatCaUser() {
        return repository.layTatCaUser();
    }
}