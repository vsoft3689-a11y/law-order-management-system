package com.example.laworder.repository;

import com.example.laworder.entity.Officer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OfficerRepository extends JpaRepository<Officer, Long> {
    Optional<Officer> findByName(String name);
    List<Officer> findByDepartment(String department);
    boolean existsByPhone(String phone);
}