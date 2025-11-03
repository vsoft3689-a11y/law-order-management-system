package com.example.laworder.controller;

import com.example.laworder.entity.Officer;
import com.example.laworder.service.OfficerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/officers")
@CrossOrigin(origins = "http://localhost:3000")
public class OfficerController {
    
    @Autowired
    private OfficerService officerService;
    
    @GetMapping
    public ResponseEntity<List<Officer>> getAllOfficers() {
        List<Officer> officers = officerService.getAllOfficers();
        return ResponseEntity.ok(officers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Officer> getOfficerById(@PathVariable Long id) {
        Officer officer = officerService.getOfficerById(id)
            .orElseThrow(() -> new RuntimeException("Officer not found with id: " + id));
        return ResponseEntity.ok(officer);
    }
    
    @PostMapping
    public ResponseEntity<Officer> createOfficer(@RequestBody Officer officer) {
        Officer createdOfficer = officerService.createOfficer(officer);
        return ResponseEntity.ok(createdOfficer);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Officer> updateOfficer(@PathVariable Long id, @RequestBody Officer officerDetails) {
        Officer updatedOfficer = officerService.updateOfficer(id, officerDetails);
        return ResponseEntity.ok(updatedOfficer);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOfficer(@PathVariable Long id) {
        officerService.deleteOfficer(id);
        return ResponseEntity.ok("Officer deleted successfully");
    }
}