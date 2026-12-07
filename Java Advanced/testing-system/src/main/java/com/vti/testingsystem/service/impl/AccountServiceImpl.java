package com.vti.testingsystem.service.impl;

import com.vti.testingsystem.entity.Account;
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
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public Account findById(Integer id) {
        return accountRepository.findById(id).orElse(null);
    }

    @Override
    public void create(Account account) {
        if (account.getDepartment() != null && account.getDepartment().getId() != null) {
            account.setDepartment(departmentRepository.findById(account.getDepartment().getId()).orElse(null));
        } else {
            account.setDepartment(null);
        }

        if (account.getPosition() != null && account.getPosition().getId() != null) {
            account.setPosition(positionRepository.findById(account.getPosition().getId()).orElse(null));
        } else {
            account.setPosition(null);
        }

        accountRepository.save(account);
    }

    @Override
    public void update(Integer id, Account accountUpdate) {
        Account account = accountRepository.findById(id).orElse(null);
        if (account == null) {
            return;
        }

        account.setEmail(accountUpdate.getEmail());
        account.setUsername(accountUpdate.getUsername());
        account.setFullName(accountUpdate.getFullName());

        if (accountUpdate.getDepartment() != null && accountUpdate.getDepartment().getId() != null) {
            account.setDepartment(departmentRepository.findById(accountUpdate.getDepartment().getId()).orElse(null));
        } else {
            account.setDepartment(null);
        }

        if (accountUpdate.getPosition() != null && accountUpdate.getPosition().getId() != null) {
            account.setPosition(positionRepository.findById(accountUpdate.getPosition().getId()).orElse(null));
        } else {
            account.setPosition(null);
        }

        accountRepository.save(account);
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }
}
