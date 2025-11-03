package com.example.laworder.service;

import com.example.laworder.entity.Complaint;
import com.example.laworder.entity.User;
import com.example.laworder.entity.Officer;
import com.example.laworder.repository.ComplaintRepository;
import com.example.laworder.repository.UserRepository;
import com.example.laworder.repository.OfficerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComplaintService {
    
    @Autowired
    private ComplaintRepository complaintRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private OfficerRepository officerRepository;
    
    public Complaint createComplaint(Complaint complaint, Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        complaint.setUser(user);
        
        // Ensure username is always set
        if (complaint.getUsername() == null || complaint.getUsername().isEmpty()) {
            // Use the username from the User entity
            complaint.setUsername(user.getUsername());
        }
        
        return complaintRepository.save(complaint);
    }
    
    public Complaint createComplaintFromRequest(String type, String description, String location, 
                                              String priority, Long userId, String username) {
        Complaint complaint = new Complaint();
        complaint.setType(type);
        complaint.setDescription(description);
        complaint.setLocation(location);
        complaint.setPriority(priority);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        complaint.setUser(user);
        
        // Ensure username is saved
        complaint.setUsername(username != null ? username : user.getUsername());
        
        return complaintRepository.save(complaint);
    }
    
    public Complaint fileComplaint(Long userId, Complaint complaint) {
        return createComplaint(complaint, userId);
    }
    
    public Complaint saveComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }
    
    // FIXED: Changed method name to match what controllers expect
    public List<Complaint> getUserComplaints(Long userId) {
        return complaintRepository.findByUserId(userId);
    }
    
    // Alias method for compatibility
    public List<Complaint> getComplaintsByUser(Long userId) {
        return getUserComplaints(userId);
    }
    
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }
    
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));
    }
    
    public List<Complaint> getComplaintsByOfficer(Long officerId) {
        return complaintRepository.findByOfficerId(officerId);
    }
    
    public Complaint updateComplaintStatus(Long id, String status) {
        Complaint complaint = getComplaintById(id);
        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }
    
    public Complaint assignOfficerToComplaint(Long complaintId, Long officerId) {
        Complaint complaint = getComplaintById(complaintId);
        Officer officer = officerRepository.findById(officerId)
            .orElseThrow(() -> new RuntimeException("Officer not found with id: " + officerId));
        
        complaint.setOfficer(officer);
        return complaintRepository.save(complaint);
    }
    
    public void deleteComplaint(Long id) {
        Complaint complaint = getComplaintById(id);
        complaintRepository.delete(complaint);
    }
}