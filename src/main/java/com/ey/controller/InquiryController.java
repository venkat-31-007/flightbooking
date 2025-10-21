package com.ey.controller;
 
import java.security.Principal;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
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

import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/inquiries")
@Validated
public class InquiryController {
 private static final Logger log=LoggerFactory.getLogger(InquiryController.class);
    @Autowired
    private InquiryServiceImpl inquiryService; // (You can switch to interface later)
 
    /** ✅ Create new inquiry */
    @PostMapping
    public ResponseEntity<?> createInquiry(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody InquiryRequestDTO dto) {
 
        // extra logic for return date validation
        if (!dto.isReturnDateValid()) {
            return ResponseEntity.badRequest().body("Return date is required for ROUND_TRIP or MULTI_CITY bookings.");
        }
 
        String email = userDetails.getUsername();
        InquiryResponseDTO created = inquiryService.createInquiryWithPassengers(email, dto);
        return ResponseEntity.status(201).body(created);
    }
 
    /** ✅ Add passengers to existing inquiry */
    @PostMapping("/{inquiryId}/add-passengers")
    public ResponseEntity<InquiryResponseDTO> addPassengers(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long inquiryId,
            @Valid @RequestBody List<PassengerDTO> passengers) {
 
        String email = userDetails.getUsername();
        InquiryResponseDTO updated = inquiryService.addPassengerToInquiry(email, inquiryId, passengers);
        return ResponseEntity.ok(updated);
    }
 
    /** ✅ Get inquiries for logged-in user */
    @GetMapping("/my")
    public ResponseEntity<List<InquiryResponseDTO>> getMyInquiries(
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        List<InquiryResponseDTO> list = inquiryService.getInquiriesForUser(email);
        return ResponseEntity.ok(list);
    }
   
     
     
    /** ✅ Get inquiry by ID */
    @GetMapping("/{inquiryId}")
    public ResponseEntity<InquiryResponseDTO> getOne(@PathVariable Long inquiryId) {
        InquiryResponseDTO dto = inquiryService.findByIdDTO(inquiryId);
        return ResponseEntity.ok(dto);
    }
 
    /** ✅ Get all inquiries (admin only) */
    @GetMapping("/all")
    public ResponseEntity<List<InquiryResponseDTO>> getAll() {
        return ResponseEntity.ok(inquiryService.getAllInquiries());
    }
 
    /** ✅ Update inquiry status */
    @PutMapping("/{inquiryId}")
    public ResponseEntity<InquiryResponseDTO> updateInquiry(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long inquiryId,
            @Valid @RequestBody InquiryRequestDTO dto) {
     
        String email = userDetails.getUsername();
        InquiryResponseDTO updated = inquiryService.updateInquiry(inquiryId, dto, email);
        return ResponseEntity.ok(updated);
    }
     
 
    /** ✅ Delete inquiry (owner or admin) */
    @DeleteMapping("/{inquiryId}")
    public ResponseEntity<?> deleteInquiry(Principal principal, @PathVariable Long inquiryId) {
        inquiryService.deleteInquiry(inquiryId, principal.getName());
        return ResponseEntity.ok("Inquiry Deleted Successfully");
    }
}
 