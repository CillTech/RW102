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
    public List<Position> getAllPositions() {
        return positionRepository.findAll();
    }
}
