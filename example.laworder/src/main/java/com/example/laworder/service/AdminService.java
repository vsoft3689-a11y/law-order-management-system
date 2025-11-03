package com.example.laworder.service;

import com.example.laworder.entity.Complaint;
import com.example.laworder.entity.Officer;
import com.example.laworder.repository.ComplaintRepository;
import com.example.laworder.repository.OfficerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final OfficerRepository officerRepository;
    private final ComplaintRepository complaintRepository;

    public AdminService(OfficerRepository officerRepository, ComplaintRepository complaintRepository) {
        this.officerRepository = officerRepository;
        this.complaintRepository = complaintRepository;
    }

    public Officer addOfficer(Officer officer) {
        return officerRepository.save(officer);
    }

    public List<Officer> getAllOfficers() {
        return officerRepository.findAll();
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Complaint assignOfficerToComplaint(Long complaintId, Long officerId) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));
        Officer officer = officerRepository.findById(officerId)
                .orElseThrow(() -> new RuntimeException("Officer not found"));
        complaint.setOfficer(officer);
        complaint.setStatus("Under Investigation");
        return complaintRepository.save(complaint);
    }

    public Complaint updateStatus(Long complaintId, String status) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));
        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }
}
