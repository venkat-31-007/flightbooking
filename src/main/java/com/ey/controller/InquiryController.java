//package com.ey.controller;
//
//import com.ey.dto.InquiryRequestDTO;
//import com.ey.dto.InquiryResponseDTO;
//import com.ey.dto.PassengerDTO;
//
//import com.ey.entity.Inquiry;
//
//import com.ey.service.InquiryService;
//
//import org.springframework.http.ResponseEntity;
//
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//
//import org.springframework.security.core.userdetails.UserDetails;
//
//import org.springframework.validation.annotation.Validated;
//
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//
//@RequestMapping("/api/inquiries")
//
//public class InquiryController {
//
//	private final InquiryService inquiryService;
//
//	public InquiryController(InquiryService inquiryService) {
//		super();
//		this.inquiryService = inquiryService;
//	}
//
//	// --- Create Inquiry with Passengers ---
//
//	@PostMapping
//
//	public ResponseEntity<Inquiry> createInquiry(
//
//			@RequestBody InquiryRequestDTO dto,
//
//			@AuthenticationPrincipal UserDetails userDetails) {
//
//		Inquiry inquiry = inquiryService.createInquiryWithPassengers(userDetails.getUsername(), dto);
//
//		return ResponseEntity.status(201).body(inquiry);
//
//	}
//
//	// --- Add Passengers to an existing Inquiry ---
//
//	@PostMapping("/{inquiryId}/passengers")
//
//	public ResponseEntity<Inquiry> addPassengerToInquiry(
//
//			@PathVariable Long inquiryId,
//
//			@RequestBody List<PassengerDTO> passengers,
//
//			@AuthenticationPrincipal UserDetails userDetails) {
//
//		Inquiry updated = inquiryService.addPassengerToInquiry(userDetails.getUsername(), inquiryId, passengers);
//
//		return ResponseEntity.ok(updated);
//
//	}
//
//	// --- Get all Inquiries for logged-in User ---
//
//	@GetMapping("/my")
//
//	public ResponseEntity<List<Inquiry>> getUserInquiries(
//
//			@AuthenticationPrincipal UserDetails userDetails) {
//
//		List<Inquiry> inquiries = inquiryService.getInquiriesForUser(userDetails.getUsername());
//
//		return ResponseEntity.ok(inquiries);
//
//	}
//
//	// --- Get all Inquiries (Admin only ideally) ---
//
//	@GetMapping
//
//	public ResponseEntity<List<Inquiry>> getAllInquiries() {
//
//		List<Inquiry> inquiries = inquiryService.getAllInquiries();
//
//		return ResponseEntity.ok(inquiries);
//
//	}
//
//	// --- Get Inquiry by ID ---
//
//	@GetMapping("/{inquiryId}")
//
//	public ResponseEntity<Inquiry> findById(@PathVariable Long inquiryId) {
//
//		Inquiry inquiry = inquiryService.findById(inquiryId);
//
//		return ResponseEntity.ok(inquiry);
//
//	}
//
//	// --- Update Inquiry Status (Admin only) ---
//
//	@PutMapping("/{inquiryId}/status")
//
//	public ResponseEntity<Inquiry> updateStatus(
//
//			@PathVariable Long inquiryId,
//
//			@RequestParam String status,
//
//			@AuthenticationPrincipal UserDetails userDetails) {
//
//		Inquiry updated = inquiryService.updateInquiryStatus(inquiryId, status, userDetails.getUsername());
//
//		return ResponseEntity.ok(updated);
//
//	}
//
//	// --- Delete Inquiry (Owner or Admin) ---
//
//	@DeleteMapping("/{inquiryId}")
//
//	public ResponseEntity<Void> deleteInquiry(
//
//			@PathVariable Long inquiryId,
//
//			@AuthenticationPrincipal UserDetails userDetails) {
//
//		inquiryService.deleteInquiry(inquiryId, userDetails.getUsername());
//
//		return ResponseEntity.noContent().build();
//
//	}
//
//}
package com.ey.controller;
 
import com.ey.dto.InquiryRequestDTO;
import com.ey.dto.InquiryResponseDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Inquiry;
import com.ey.service.InquiryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
import java.util.stream.Collectors;
 
@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {
 
    private final InquiryService inquiryService;
 
    public InquiryController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }
 
    // --- Create Inquiry with Passengers ---
    @PostMapping
    public ResponseEntity<InquiryResponseDTO> createInquiry(
            @RequestBody InquiryRequestDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        Inquiry inquiry = inquiryService.createInquiryWithPassengers(userDetails.getUsername(), dto);
        return ResponseEntity.status(201).body(toResponseDTO(inquiry));
    }
 
    // --- Add Passengers to an existing Inquiry ---
    @PostMapping("/{inquiryId}/passengers")
    public ResponseEntity<InquiryResponseDTO> addPassengerToInquiry(
            @PathVariable Long inquiryId,
            @RequestBody List<PassengerDTO> passengers,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        Inquiry updated = inquiryService.addPassengerToInquiry(userDetails.getUsername(), inquiryId, passengers);
        return ResponseEntity.ok(toResponseDTO(updated));
    }
 
    // --- Get all Inquiries for logged-in User ---
    @GetMapping("/my")
    public ResponseEntity<List<InquiryResponseDTO>> getUserInquiries(
            @AuthenticationPrincipal UserDetails userDetails) {
 
        List<Inquiry> inquiries = inquiryService.getInquiriesForUser(userDetails.getUsername());
        List<InquiryResponseDTO> response = inquiries.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
 
    // --- Get all Inquiries (Admin only ideally) ---
    @GetMapping
    public ResponseEntity<List<InquiryResponseDTO>> getAllInquiries() {
        List<Inquiry> inquiries = inquiryService.getAllInquiries();
        List<InquiryResponseDTO> response = inquiries.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
 
    // --- Get Inquiry by ID ---
    @GetMapping("/{inquiryId}")
    public ResponseEntity<InquiryResponseDTO> findById(@PathVariable Long inquiryId) {
        Inquiry inquiry = inquiryService.findById(inquiryId);
        return ResponseEntity.ok(toResponseDTO(inquiry));
    }
 
    // --- Update Inquiry Status (Admin only) ---
    @PutMapping("/{inquiryId}/status")
    public ResponseEntity<InquiryResponseDTO> updateStatus(
            @PathVariable Long inquiryId,
            @RequestParam String status,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        Inquiry updated = inquiryService.updateInquiryStatus(inquiryId, status, userDetails.getUsername());
        return ResponseEntity.ok(toResponseDTO(updated));
    }
 
    // --- Delete Inquiry (Owner or Admin) ---
    @DeleteMapping("/{inquiryId}")
    public ResponseEntity<Void> deleteInquiry(
            @PathVariable Long inquiryId,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        inquiryService.deleteInquiry(inquiryId, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
 
    // --- Helper method to convert Inquiry -> InquiryResponseDTO ---
    private InquiryResponseDTO toResponseDTO(Inquiry inquiry) {
        InquiryResponseDTO dto = new InquiryResponseDTO();
        dto.setInquiryId(inquiry.getInquiryId());
        dto.setUserId(inquiry.getUser().getUserId());
        dto.setFlightId(inquiry.getFlight().getFlightId());
        dto.setBookingOptions(inquiry.getBookingType().name());
        dto.setDepartureDate(inquiry.getDepartureDate());
        dto.setReturnDate(inquiry.getReturnDate());
        dto.setPassengerCount(inquiry.getPassengerCount());
        dto.setContactNumber(inquiry.getContactNumber());
        dto.setEmail(inquiry.getEmail());
        dto.setPreferredContactTime(inquiry.getPreferredContactTime());
        dto.setStatus(inquiry.getStatus());
        dto.setCreatedAt(inquiry.getCreatedAt());
        dto.setPassengers(inquiry.getPassengers().stream()
                .map(p -> {
                    PassengerDTO passengerDTO = new PassengerDTO();
                    passengerDTO.setName(p.getName());
                    passengerDTO.setAge(p.getAge());
                    passengerDTO.setGender(p.getGender().name());
                    return passengerDTO;
                }).collect(Collectors.toList()));
        return dto;
    }
}
 