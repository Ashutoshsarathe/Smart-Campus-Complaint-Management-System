
package com.lnct.smartcampus.controller;

import com.lnct.smartcampus.dto.ComplaintResponse;
import com.lnct.smartcampus.entity.Complaint;
import com.lnct.smartcampus.service.ComplaintService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // Convert Complaint Entity into Response DTO
    private ComplaintResponse convertToResponse(Complaint complaint) {

        return new ComplaintResponse(
                complaint.getId(),
                complaint.getTitle(),
                complaint.getDescription(),
                complaint.getCategory(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getCreatedAt(),
                complaint.getStudent().getId(),
                complaint.getStudent().getName());
    }

    // Create Complaint
    @PostMapping
    public ResponseEntity<ComplaintResponse> createComplaint(
            @RequestBody Complaint complaint,
            @RequestParam Long studentId) {

        Complaint savedComplaint = complaintService.createComplaint(complaint, studentId);

        return new ResponseEntity<>(
                convertToResponse(savedComplaint),
                HttpStatus.CREATED);
    }

    // Get All Complaints
    @GetMapping
    public ResponseEntity<List<ComplaintResponse>> getAllComplaints() {

        List<ComplaintResponse> complaints = complaintService.getAllComplaints()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(complaints);
    }

    // Get Complaint By ID
    @GetMapping("/{id}")
    public ResponseEntity<ComplaintResponse> getComplaintById(
            @PathVariable Long id) {

        Complaint complaint = complaintService.getComplaintById(id);

        return ResponseEntity.ok(
                convertToResponse(complaint));
    }

    // Update Complaint Status
    @PutMapping("/{id}/status")
    public ResponseEntity<ComplaintResponse> updateComplaintStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Complaint complaint = complaintService.updateComplaintStatus(id, status);

        return ResponseEntity.ok(
                convertToResponse(complaint));
    }

    // Complaint Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Long>> getComplaintDashboard() {

        Map<String, Long> dashboard = complaintService.getComplaintDashboard();

        return ResponseEntity.ok(dashboard);
    }

}
