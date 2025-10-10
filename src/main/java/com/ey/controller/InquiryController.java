package com.ey.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.InquiryRequestDTO;
import com.ey.dto.InquiryResponseDTO;
import com.ey.dto.PassengerDTO;
import com.ey.service.InquiryServiceImpl;
 
@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {
	 @Autowired
    private  InquiryServiceImpl inquiryService; // using impl directly (or use interface)

	@PostMapping
    public ResponseEntity<InquiryResponseDTO> createInquiry(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody InquiryRequestDTO dto) {
        String email = userDetails.getUsername();
        InquiryResponseDTO created = inquiryService.createInquiryWithPassengers(email, dto);
        return ResponseEntity.status(201).body(created);
    }
 
    @PostMapping("/{inquiryId}/add-passengers")
    public ResponseEntity<InquiryResponseDTO> addPassengers(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long inquiryId,
            @RequestBody List<PassengerDTO> passengers) {
        String email = userDetails.getUsername();
        InquiryResponseDTO updated = inquiryService.addPassengerToInquiry(email, inquiryId, passengers);
        return ResponseEntity.ok(updated);
    }
 
    @GetMapping("/my")
    public ResponseEntity<List<InquiryResponseDTO>> getMyInquiries(@AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        List<InquiryResponseDTO> list = inquiryService.getInquiriesForUser(email);
        return ResponseEntity.ok(list);
    }
 
    @GetMapping("/{inquiryId}")
    public ResponseEntity<InquiryResponseDTO> getOne(@PathVariable Long inquiryId) {
        InquiryResponseDTO dto = inquiryService.findByIdDTO(inquiryId);
        return ResponseEntity.ok(dto);
    }
 
    @GetMapping("/all")
    public ResponseEntity<List<InquiryResponseDTO>> getAll() {
        return ResponseEntity.ok(inquiryService.getAllInquiries());
    }
 
    @PutMapping("/{inquiryId}/status")
    public ResponseEntity<InquiryResponseDTO> updateStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long inquiryId,
            @RequestParam String status) {
        InquiryResponseDTO updated = inquiryService.updateInquiryStatus(inquiryId, status, userDetails.getUsername());
        return ResponseEntity.ok(updated);
    }
 
    @DeleteMapping("/{inquiryId}")
    public ResponseEntity<?> deleteInquiry(
            Principal principal,
            @PathVariable Long inquiryId) {
        inquiryService.deleteInquiry(inquiryId, principal.getName());
        return ResponseEntity.ok("Inquiry Deleted Successfully");
    }
}
 
 
 