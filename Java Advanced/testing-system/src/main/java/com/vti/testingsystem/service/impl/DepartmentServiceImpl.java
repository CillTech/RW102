package com.vti.testingsystem.service.impl;

import com.vti.testingsystem.entity.Department;
import com.vti.testingsystem.repository.DepartmentRepository;
import com.vti.testingsystem.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
}
