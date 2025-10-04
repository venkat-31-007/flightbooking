package com.ey.controller;

import com.ey.dto.InquiryRequestDTO;

import com.ey.dto.PassengerDTO;

import com.ey.entity.Inquiry;

import com.ey.service.InquiryService;

import org.springframework.http.ResponseEntity;

import org.springframework.security.core.annotation.AuthenticationPrincipal;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/inquiries")

public class InquiryController {
    
    private final InquiryService inquiryService;

    public InquiryController(InquiryService inquiryService) {
		super();
		this.inquiryService = inquiryService;
	}

	// --- Create Inquiry with Passengers ---

    @PostMapping

    public ResponseEntity<Inquiry> createInquiry(

           @RequestBody InquiryRequestDTO dto,

            @AuthenticationPrincipal UserDetails userDetails) {

        Inquiry inquiry = inquiryService.createInquiryWithPassengers(userDetails.getUsername(), dto);

        return ResponseEntity.status(201).body(inquiry);

    }

    // --- Add Passengers to an existing Inquiry ---

    @PostMapping("/{inquiryId}/passengers")

    public ResponseEntity<Inquiry> addPassengerToInquiry(

            @PathVariable Long inquiryId,

            @RequestBody List<PassengerDTO> passengers,

            @AuthenticationPrincipal UserDetails userDetails) {

        Inquiry updated = inquiryService.addPassengerToInquiry(userDetails.getUsername(), inquiryId, passengers);

        return ResponseEntity.ok(updated);

    }

    // --- Get all Inquiries for logged-in User ---

    @GetMapping("/my")

    public ResponseEntity<List<Inquiry>> getUserInquiries(

            @AuthenticationPrincipal UserDetails userDetails) {

        List<Inquiry> inquiries = inquiryService.getInquiriesForUser(userDetails.getUsername());

        return ResponseEntity.ok(inquiries);

    }

    // --- Get all Inquiries (Admin only ideally) ---

    @GetMapping

    public ResponseEntity<List<Inquiry>> getAllInquiries() {

        List<Inquiry> inquiries = inquiryService.getAllInquiries();

        return ResponseEntity.ok(inquiries);

    }

    // --- Get Inquiry by ID ---

    @GetMapping("/{id}")

    public ResponseEntity<Inquiry> findById(@PathVariable Long id) {

        Inquiry inquiry = inquiryService.findById(id);

        return ResponseEntity.ok(inquiry);

    }

    // --- Update Inquiry Status (Admin only) ---

    @PutMapping("/{id}/status")

    public ResponseEntity<Inquiry> updateStatus(

            @PathVariable Long id,

            @RequestParam String status,

            @AuthenticationPrincipal UserDetails userDetails) {

        Inquiry updated = inquiryService.updateInquiryStatus(id, status, userDetails.getUsername());

        return ResponseEntity.ok(updated);

    }

    // --- Delete Inquiry (Owner or Admin) ---

    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteInquiry(

            @PathVariable Long id,

            @AuthenticationPrincipal UserDetails userDetails) {

        inquiryService.deleteInquiry(id, userDetails.getUsername());

        return ResponseEntity.noContent().build();

    }

}
 