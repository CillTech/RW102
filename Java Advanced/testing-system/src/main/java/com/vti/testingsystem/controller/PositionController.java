package com.vti.testingsystem.controller;

import com.vti.testingsystem.entity.Position;
import com.vti.testingsystem.service.IPositionService;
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
@RequestMapping("/api/v1/positions")
@CrossOrigin("*")
public class PositionController {

    @Autowired
    private IPositionService positionService;

    @GetMapping
    public List<Position> findAll() {
        return positionService.findAll();
    }

    @GetMapping("/{id}")
    public Position findById(@PathVariable(name = "id") Integer id) {
        return positionService.findById(id);
    }

    @PostMapping
    public void create(@RequestBody Position position) {
        positionService.create(position);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Position positionUpdate) {
        positionService.update(id, positionUpdate);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable(name = "id") Integer id) {
        positionService.deleteById(id);
    }
}
