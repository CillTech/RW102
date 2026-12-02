package com.repository;

import com.entity.GroupAccount;
import java.util.List;

public interface IGroupAccountRepository {
    List<GroupAccount> findAll();
    List<GroupAccount> findByGroupId(int groupId);
    GroupAccount findById(int groupId, int accountId);
    void create(int groupId, int accountId);
    void update(GroupAccount groupAccount, int groupId, int accountId);
    void delete(int groupId, int accountId);
}