package com.vti.testingsystem.controller;

import com.vti.testingsystem.entity.Department;
import com.vti.testingsystem.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class DepartmentController {

    @Autowired
    private IDepartmentService departmentService;

    @GetMapping("api/v1/departments")
    public List<Department> findAll() {
        return departmentService.findAll();
    }
}
