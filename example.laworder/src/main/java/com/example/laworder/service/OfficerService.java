package com.example.laworder.service;

import com.example.laworder.entity.Officer;
import com.example.laworder.repository.OfficerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OfficerService {
    
    @Autowired
    private OfficerRepository officerRepository;
    
    public List<Officer> getAllOfficers() {
        return officerRepository.findAll();
    }
    
    public Optional<Officer> getOfficerById(Long id) {
        return officerRepository.findById(id);
    }
    
    public Officer createOfficer(Officer officer) {
        return officerRepository.save(officer);
    }
    
    public Officer updateOfficer(Long id, Officer officerDetails) {
        Officer officer = officerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Officer not found with id: " + id));
        
        officer.setName(officerDetails.getName());
        officer.setDepartment(officerDetails.getDepartment());
        officer.setPhone(officerDetails.getPhone());
        // Remove email line since Officer entity doesn't have email field
        // officer.setEmail(officerDetails.getEmail());
        
        return officerRepository.save(officer);
    }
    
    public void deleteOfficer(Long id) {
        Officer officer = officerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Officer not found with id: " + id));
        officerRepository.delete(officer);
    }
    
    public List<Officer> getOfficersByDepartment(String department) {
        return officerRepository.findByDepartment(department);
    }
}