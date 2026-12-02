package com;

import com.entity.Account;
import com.entity.Department;
import com.entity.Group;
import com.entity.GroupAccount;
import com.repository.IAccountRepository;
import com.repository.IDepartmentRepository;
import com.repository.IGroupAccountRepository;
import com.repository.IGroupRepository;
import com.repository.impl.AccountRepositoryImpl;
import com.repository.impl.DepartmentRepositoryImpl;
import com.repository.impl.GroupAccountRepositoryImpl;
import com.repository.impl.GroupRepositoryImpl;
import com.utils.HibernateUtils;

public class App {
    public static void main(String[] args) {
        IDepartmentRepository depRepo = new DepartmentRepositoryImpl();
        IAccountRepository accRepo = new AccountRepositoryImpl();
        IGroupRepository groupRepo = new GroupRepositoryImpl();
        IGroupAccountRepository groupAccRepo = new GroupAccountRepositoryImpl();

        try {
            // 1. Test Department CRUD
            System.out.println("=== DANH SÁCH DEPARTMENT ===");
            Department newDep = Department.builder().name("Phong Ky Thuat Test").build();
            depRepo.create(newDep);
            depRepo.findAll().forEach(System.out::println);

            newDep.setName("Phong Ky Thuat Updated");
            depRepo.update(newDep, newDep.getId());
            System.out.println("Sau khi update: " + depRepo.findById(newDep.getId()));

            // 2. Test Account CRUD
            System.out.println("\n=== DANH SÁCH ACCOUNT ===");
            Account newAcc = Account.builder()
                    .email("test.hibernate@gmail.com")
                    .username("testhibernate")
                    .fullName("Nguyen Van Test")
                    .department(newDep)
                    .positionId(1)
                    .build();
            accRepo.create(newAcc);
            accRepo.findByName("test").forEach(System.out::println);

            // 3. Test Group CRUD
            System.out.println("\n=== DANH SÁCH GROUP ===");
            Group newGroup = Group.builder()
                    .name("Nhom Java")
                    .creator(newAcc)
                    .build();
            groupRepo.create(newGroup);
            groupRepo.findAll().forEach(System.out::println);

            // 4. Test GroupAccount CRUD
            System.out.println("\n=== DANH SÁCH GROUP_ACCOUNT ===");
            groupAccRepo.create(newGroup.getId(), newAcc.getId());
            GroupAccount ga = groupAccRepo.findById(newGroup.getId(), newAcc.getId());
            System.out.println("Đã thêm thành viên vào nhóm: " + ga);

            groupAccRepo.delete(newGroup.getId(), newAcc.getId());
            groupRepo.delete(newGroup.getId());
            accRepo.delete(newAcc.getId());
            depRepo.delete(newDep.getId());
            System.out.println("\n>> Đã hoàn thành test CRUD và dọn dữ liệu.");

        } finally {
            HibernateUtils.shutdown();
        }
    }
}