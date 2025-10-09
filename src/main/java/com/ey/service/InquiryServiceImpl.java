package com.ey.service;
 
import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ey.Repository.FlightRepository;
import com.ey.Repository.InquiryRepository;
import com.ey.Repository.UserRepository;
import com.ey.dto.InquiryRequestDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Flight;
import com.ey.entity.Inquiry;
import com.ey.entity.Passenger;
import com.ey.entity.User;
import com.ey.enums.BookingOption;
import com.ey.enums.Gender;
import com.ey.enums.InquiryStatus;
import com.ey.exception.ResourceNotFoundException;
 
@Service
@Transactional
public class InquiryServiceImpl implements InquiryService {
 
    @Autowired
    private InquiryRepository inquiryRepo;
 
    @Autowired
    private UserRepository userRepo;
 
    @Autowired
    private FlightRepository flightRepo;
 
    // ✅ Create new Inquiry with Passengers
    @Override
    public Inquiry createInquiryWithPassengers(String email, InquiryRequestDTO dto) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
 
        Flight flight = flightRepo.findById(dto.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + dto.getFlightId()));
 
        Inquiry inquiry = new Inquiry();
        inquiry.setUser(user);
        inquiry.setFlight(flight);
        inquiry.setBookingType(BookingOption.valueOf(dto.getBookingOptions().toUpperCase()));
        inquiry.setDepartureDate(dto.getDepartureDate());
        inquiry.setReturnDate(dto.getReturnDate());
        inquiry.setPassengerCount(dto.getPassengerCount());
        inquiry.setContactNumber(dto.getContactNumber());
        inquiry.setEmail(dto.getEmail());
        inquiry.setPreferredContactTime(dto.getPreferredContactTime());
        inquiry.setStatus(InquiryStatus.PENDING);
 
        // Add passengers
        if (dto.getPassengers() != null) {
            for (PassengerDTO pdto : dto.getPassengers()) {
                Passenger p = new Passenger();
                p.setName(pdto.getName());
                p.setAge(pdto.getAge());
                p.setGender(Gender.valueOf(pdto.getGender().toUpperCase()));
                p.setInquiry(inquiry);
                inquiry.getPassengers().add(p);
            }
        }
 
        return inquiryRepo.save(inquiry);
    }
 
    // ✅ Add passengers later
    @Override
    public Inquiry addPassengerToInquiry(String username, Long inquiryId, List<PassengerDTO> passengers) {
        Inquiry inquiry = inquiryRepo.findById(inquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with ID: " + inquiryId));
 
        if (!inquiry.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException("You cannot modify someone else's inquiry");
        }
 
        for (PassengerDTO pdto : passengers) {
            Passenger p = new Passenger();
            p.setName(pdto.getName());
            p.setAge(pdto.getAge());
            p.setGender(Gender.valueOf(pdto.getGender().toUpperCase()));
            p.setInquiry(inquiry);
            inquiry.getPassengers().add(p);
        }
 
        return inquiryRepo.save(inquiry);
    }
 
    // ✅ Get all inquiries of a user
    @Override
    public List<Inquiry> getInquiriesForUser(String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        return inquiryRepo.findByUser_UserId(user.getUserId());
    }
 
    // ✅ Get all inquiries (admin)
    @Override
    public List<Inquiry> getAllInquiries() {
        return inquiryRepo.findAll();
    }
 
    // ✅ Update inquiry status
    @Override
    public Inquiry updateInquiryStatus(Long inquiryId, String status, String username) {
        Inquiry inquiry = inquiryRepo.findById(inquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with ID: " + inquiryId));
 
        inquiry.setStatus(InquiryStatus.valueOf(status.toUpperCase()));
        return inquiryRepo.save(inquiry);
    }
 
    // ✅ Find by ID
    @Override
    public Inquiry findById(Long inquiryId) {
        return inquiryRepo.findById(inquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));
    }
 
    // ✅ Delete inquiry
    @Override
    public void deleteInquiry(Long inquiryId, String principalName) {
        Inquiry inquiry = inquiryRepo.findById(inquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));
     
        // Resolve current user from DB by email (adjust to findByUsername if your token has username)
        User currentUser = userRepo.findByEmail(principalName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + principalName));
     
        boolean isOwner = inquiry.getUser() != null &&
                          inquiry.getUser().getUserId().equals(currentUser.getUserId());
     
        // Check authorities from SecurityContext to detect ADMIN
        org.springframework.security.core.Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = false;
        if (auth != null && auth.getAuthorities() != null) {
            isAdmin = auth.getAuthorities().stream()
                         .map(GrantedAuthority::getAuthority)
                         .anyMatch(a -> a.equals("ROLE_ADMIN") || a.equals("ADMIN"));
        }
     
        if (!isOwner && !isAdmin) {
            throw new AccessDeniedException("You cannot delete someone else's inquiry");
        }
     
        // If you need to also cascade/cleanup passengers, inquiryRepo.delete handles cascade when configured
        inquiryRepo.delete(inquiry);
    }
}
 