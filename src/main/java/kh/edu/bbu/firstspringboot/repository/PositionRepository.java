package kh.edu.bbu.firstspringboot.repository;

import kh.edu.bbu.firstspringboot.models.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PositionRepository extends JpaRepository<Position, Long> {
    List<Position> findAllByStatus(String status);
}
