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
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findById(Integer id) {
        return departmentRepository.findById(id).orElse(null);
    }

    @Override
    public void create(Department department) {
        departmentRepository.save(department);
    }

    @Override
    public void update(Integer id, Department departmentUpdate) {
        Department department = departmentRepository.findById(id).orElse(null);
        if (department == null) {
            return;
        }
        department.setName(departmentUpdate.getName());
        departmentRepository.save(department);
    }

    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }
}
