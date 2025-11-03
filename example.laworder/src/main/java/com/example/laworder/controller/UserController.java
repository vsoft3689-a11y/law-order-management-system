package com.example.laworder.controller;

import com.example.laworder.entity.Complaint;
import com.example.laworder.service.ComplaintService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final ComplaintService complaintService;

    public UserController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping("/complaint/file")
    public Complaint fileComplaint(@RequestParam Long userId, @RequestBody Complaint complaint) {
        return complaintService.fileComplaint(userId, complaint);
    }

    @GetMapping("/complaints/{userId}")
    public List<Complaint> getComplaintsByUser(@PathVariable Long userId) {
        return complaintService.getComplaintsByUser(userId);
    }
}
