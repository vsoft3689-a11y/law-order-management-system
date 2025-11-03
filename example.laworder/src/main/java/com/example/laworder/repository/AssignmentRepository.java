package com.example.laworder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.laworder.entity.Assignment;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByOfficerId(Long officerId);
}
