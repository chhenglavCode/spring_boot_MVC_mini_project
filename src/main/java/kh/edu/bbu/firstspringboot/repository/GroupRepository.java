package kh.edu.bbu.firstspringboot.repository;

import kh.edu.bbu.firstspringboot.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
    List<Group> findAllByStatus(String status);
    Optional<Group> findByIdAndStatus(int id, String status);

}