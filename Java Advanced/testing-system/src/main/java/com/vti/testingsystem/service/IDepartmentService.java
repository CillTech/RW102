package com.vti.testingsystem.service;

import com.vti.testingsystem.entity.Department;

import java.util.List;

public interface IDepartmentService {

    List<Department> findAll();

    Department findById(Integer id);

    void create(Department department);

    void update(Integer id, Department departmentUpdate);

    void deleteById(Integer id);
}
