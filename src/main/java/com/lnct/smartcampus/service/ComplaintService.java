
package com.lnct.smartcampus.service;

import com.lnct.smartcampus.entity.Complaint;
import com.lnct.smartcampus.entity.Student;
import com.lnct.smartcampus.repository.ComplaintRepository;
import com.lnct.smartcampus.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final StudentRepository studentRepository;

    // Constructor Injection
    public ComplaintService(
            ComplaintRepository complaintRepository,
            StudentRepository studentRepository) {

        this.complaintRepository = complaintRepository;
        this.studentRepository = studentRepository;
    }

    // Create Complaint
    public Complaint createComplaint(Complaint complaint, Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));

        complaint.setStudent(student);

        return complaintRepository.save(complaint);
    }

    // Get All Complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // Get Complaint By ID
    public Complaint getComplaintById(Long id) {

        return complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found with ID: " + id));
    }

    // Update Complaint Status
    public Complaint updateComplaintStatus(Long id, String status) {

        Complaint complaint = getComplaintById(id);

        complaint.setStatus(status);

        return complaintRepository.save(complaint);
    }

    // Get Complaint Dashboard Statistics
    public Map<String, Long> getComplaintDashboard() {

        long totalComplaints = complaintRepository.count();

        long pendingComplaints = complaintRepository.countByStatus("PENDING");

        long inProgressComplaints = complaintRepository.countByStatus("IN_PROGRESS");

        long resolvedComplaints = complaintRepository.countByStatus("RESOLVED");

        return Map.of(
                "totalComplaints", totalComplaints,
                "pendingComplaints", pendingComplaints,
                "inProgressComplaints", inProgressComplaints,
                "resolvedComplaints", resolvedComplaints);
    }

}
