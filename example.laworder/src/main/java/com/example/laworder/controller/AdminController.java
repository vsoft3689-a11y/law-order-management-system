package com.example.laworder.controller;

import com.example.laworder.entity.Complaint;
import com.example.laworder.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final ComplaintService complaintService;

    public AdminController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/complaints")
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    @PostMapping("/complaint/assign")
    public Complaint assignOfficer(@RequestParam Long complaintId, @RequestParam Long officerId) {
        return complaintService.assignOfficerToComplaint(complaintId, officerId);
    }

    @DeleteMapping("/complaint/delete")
    public void deleteComplaint(@RequestParam Long complaintId) {
        complaintService.deleteComplaint(complaintId);
    }
}
