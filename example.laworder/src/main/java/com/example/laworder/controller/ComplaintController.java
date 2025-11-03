package com.example.laworder.controller;

import com.example.laworder.entity.Complaint;
import com.example.laworder.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:3000")
public class ComplaintController {
    
    @Autowired
    private ComplaintService complaintService;
    
    @PostMapping
    public ResponseEntity<Complaint> createComplaint(@RequestBody Complaint complaint) {
        Complaint savedComplaint = complaintService.createComplaint(complaint, complaint.getUser().getId());
        return ResponseEntity.ok(savedComplaint);
    }
    
    @PostMapping("/file/{userId}")
    public ResponseEntity<Complaint> fileComplaint(
            @PathVariable Long userId,
            @RequestBody Map<String, String> complaintData) {
        
        String type = complaintData.get("type");
        String description = complaintData.get("description");
        String location = complaintData.get("location");
        String priority = complaintData.get("priority");
        String username = complaintData.get("username");
        
        Complaint complaint = complaintService.createComplaintFromRequest(
            type, description, location, priority, userId, username);
        
        return ResponseEntity.ok(complaint);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Complaint>> getUserComplaints(@PathVariable Long userId) {
        // FIXED: Use the correct method name
        List<Complaint> complaints = complaintService.getUserComplaints(userId);
        return ResponseEntity.ok(complaints);
    }
    
    @GetMapping
    public ResponseEntity<List<Complaint>> getAllComplaints() {
        List<Complaint> complaints = complaintService.getAllComplaints();
        return ResponseEntity.ok(complaints);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Complaint> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> status) {
        Complaint complaint = complaintService.updateComplaintStatus(id, status.get("status"));
        return ResponseEntity.ok(complaint);
    }
}