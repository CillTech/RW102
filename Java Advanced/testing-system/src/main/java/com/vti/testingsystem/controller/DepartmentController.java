package com.vti.testingsystem.controller;

import com.vti.testingsystem.entity.Department;
import com.vti.testingsystem.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
@CrossOrigin("*")
public class DepartmentController {

    @Autowired
    private IDepartmentService departmentService;

    @GetMapping
    public List<Department> findAll() {
        return departmentService.findAll();
    }

    @GetMapping("/{id}")
    public Department findById(@PathVariable(name = "id") Integer id) {
        return departmentService.findById(id);
    }

    @PostMapping
    public void create(@RequestBody Department department) {
        departmentService.create(department);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Department departmentUpdate) {
        departmentService.update(id, departmentUpdate);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable(name = "id") Integer id) {
        departmentService.deleteById(id);
    }
}
