package com.vti.testingsystem.service.impl;

import com.vti.testingsystem.entity.Account;
import com.vti.testingsystem.entity.Department;
import com.vti.testingsystem.entity.Position;
import com.vti.testingsystem.repository.AccountRepository;
import com.vti.testingsystem.repository.DepartmentRepository;
import com.vti.testingsystem.repository.PositionRepository;
import com.vti.testingsystem.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private PositionRepository positionRepository;

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountById(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Account có ID = " + id));
    }

    @Override
    public Account createAccount(Account account) {
        if (accountRepository.existsByEmail(account.getEmail())) {
            throw new IllegalArgumentException("Email '" + account.getEmail() + "' đã tồn tại!");
        }
        if (accountRepository.existsByUsername(account.getUsername())) {
            throw new IllegalArgumentException("Username '" + account.getUsername() + "' đã tồn tại!");
        }

        account.setId(null);
        account.setDepartment(findDepartment(account.getDepartment()));
        account.setPosition(findPosition(account.getPosition()));

        return accountRepository.save(account);
    }

    @Override
    public Account updateAccount(Integer id, Account account) {
        Account existing = getAccountById(id);

        if (accountRepository.existsByEmailAndIdNot(account.getEmail(), id)) {
            throw new IllegalArgumentException("Email '" + account.getEmail() + "' đã được sử dụng!");
        }
        if (accountRepository.existsByUsernameAndIdNot(account.getUsername(), id)) {
            throw new IllegalArgumentException("Username '" + account.getUsername() + "' đã được sử dụng!");
        }

        existing.setEmail(account.getEmail());
        existing.setUsername(account.getUsername());
        existing.setFullName(account.getFullName());
        existing.setDepartment(findDepartment(account.getDepartment()));
        existing.setPosition(findPosition(account.getPosition()));
        if (account.getCreateDate() != null) {
            existing.setCreateDate(account.getCreateDate());
        }

        return accountRepository.save(existing);
    }

    @Override
    public void deleteAccount(Integer id) {
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy Account có ID = " + id);
        }
        accountRepository.deleteById(id);
    }

    private Department findDepartment(Department department) {
        if (department == null || department.getId() == null) {
            return null;
        }
        return departmentRepository.findById(department.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Department có ID = " + department.getId()));
    }

    private Position findPosition(Position position) {
        if (position == null || position.getId() == null) {
            return null;
        }
        return positionRepository.findById(position.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Position có ID = " + position.getId()));
    }
}
