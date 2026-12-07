package com.vti.testingsystem.controller;

import com.vti.testingsystem.entity.Account;
import com.vti.testingsystem.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AccountController {

    @Autowired
    private IAccountService accountService;

    @GetMapping("api/v1/accounts")
    public List<Account> findAll() {
        return accountService.findAll();
    }

    @GetMapping("api/v1/accounts/{id}")
    public Account findById(@PathVariable(name = "id") Integer id) {
        return accountService.findById(id);
    }

    @PostMapping("api/v1/accounts")
    public void create(@RequestBody Account account) {
        accountService.create(account);
    }

    @PutMapping("api/v1/accounts/{id}")
    public void update(@PathVariable Integer id, @RequestBody Account accountUpdate) {
        accountService.update(id, accountUpdate);
    }

    @DeleteMapping("api/v1/accounts/{id}")
    public void deleteById(@PathVariable(name = "id") Integer id) {
        accountService.deleteById(id);
    }
}
