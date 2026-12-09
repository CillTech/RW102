package com.vti.testingsystem.service.impl;

import com.vti.testingsystem.entity.Position;
import com.vti.testingsystem.repository.PositionRepository;
import com.vti.testingsystem.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements IPositionService {

    @Autowired
    private PositionRepository positionRepository;

    @Override
    public List<Position> findAll() {
        return positionRepository.findAll();
    }

    @Override
    public Position findById(Integer id) {
        return positionRepository.findById(id).orElse(null);
    }

    @Override
    public void create(Position position) {
        positionRepository.save(position);
    }

    @Override
    public void update(Integer id, Position positionUpdate) {
        Position position = positionRepository.findById(id).orElse(null);
        if (position == null) {
            return;
        }
        position.setName(positionUpdate.getName());
        positionRepository.save(position);
    }

    @Override
    public void deleteById(Integer id) {
        positionRepository.deleteById(id);
    }
}
