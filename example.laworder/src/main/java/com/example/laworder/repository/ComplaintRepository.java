package com.example.laworder.repository;

import com.example.laworder.entity.Complaint;
import com.example.laworder.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUserId(Long userId);
    List<Complaint> findByUser(User user);
    List<Complaint> findByStatus(String status);
    List<Complaint> findByOfficerId(Long officerId);
    List<Complaint> findByType(String type);
    List<Complaint> findByPriority(String priority);
    
    @Query("SELECT c FROM Complaint c WHERE c.username IS NOT NULL")
    List<Complaint> findComplaintsWithUsername();
    
    @Query("SELECT c FROM Complaint c ORDER BY c.createdDate DESC")
    List<Complaint> findAllOrderByCreatedDateDesc();
}