package com.vti.testingsystem.service;

import com.vti.testingsystem.entity.Account;

import java.util.List;

public interface IAccountService {

    List<Account> getAllAccounts();

    Account getAccountById(Integer id);

    Account createAccount(Account account);

    Account updateAccount(Integer id, Account account);

    void deleteAccount(Integer id);
}
