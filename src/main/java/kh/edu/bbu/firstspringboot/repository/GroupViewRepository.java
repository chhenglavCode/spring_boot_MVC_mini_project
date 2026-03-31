package kh.edu.bbu.firstspringboot.repository;

import kh.edu.bbu.firstspringboot.models.views.GroupView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface GroupViewRepository extends JpaRepository<GroupView, Integer> {

}
