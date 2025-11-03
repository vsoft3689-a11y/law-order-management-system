package com.example.laworder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class StatusUpdate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String status;
    private LocalDateTime updateTime = LocalDateTime.now();

    @ManyToOne
    private Complaint complaint;

    // Getters
    public Long getId() { return id; }
    public String getStatus() { return status; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public Complaint getComplaint() { return complaint; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public void setComplaint(Complaint complaint) { this.complaint = complaint; }
}
