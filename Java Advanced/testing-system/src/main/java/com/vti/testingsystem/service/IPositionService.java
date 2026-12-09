package com.vti.testingsystem.service;

import com.vti.testingsystem.entity.Position;

import java.util.List;

public interface IPositionService {

    List<Position> findAll();

    Position findById(Integer id);

    void create(Position position);

    void update(Integer id, Position positionUpdate);

    void deleteById(Integer id);
}
