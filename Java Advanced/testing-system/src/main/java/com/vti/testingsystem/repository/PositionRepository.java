package com.vti.testingsystem.repository;

import com.vti.testingsystem.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Integer> {
}
