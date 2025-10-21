package com.ey.service;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.AccessDeniedException;

import org.springframework.security.core.Authentication;

import org.springframework.security.core.GrantedAuthority;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.ey.Repository.FlightRepository;

import com.ey.Repository.InquiryRepository;

import com.ey.Repository.UserRepository;

import com.ey.dto.InquiryRequestDTO;

import com.ey.dto.InquiryResponseDTO;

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

	// Create inquiry and return DTO

	public InquiryResponseDTO createInquiryWithPassengers(String email, InquiryRequestDTO dto) {

		User user = userRepo.findByEmail(email)

				.orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

		Flight flight = flightRepo.findById(dto.getFlightId())

				.orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + dto.getFlightId()));

		Inquiry inquiry = new Inquiry();

		inquiry.setUser(user);

		inquiry.setFlight(flight);

		inquiry.setStatus(InquiryStatus.PENDING);

		// map simple fields

		if (dto.getBookingOptions() != null) {

			inquiry.setBookingType(BookingOption.valueOf(dto.getBookingOptions().toUpperCase()));

		}

		inquiry.setDepartureDate(dto.getDepartureDate());
		if (inquiry.getBookingOption() == BookingOption.ONE_WAY) {
			inquiry.setReturnDate(null);
		} else {
			if (dto.getReturnDate() == null) {
				throw new IllegalArgumentException("Return date is required for ROUND_TRIP or MULI_CITY bookings.");
			}
		}

		inquiry.setReturnDate(dto.getReturnDate());

		inquiry.setPassengerCount(dto.getPassengerCount());

		inquiry.setContactNumber(dto.getContactNumber());

		inquiry.setEmail(dto.getEmail());

		inquiry.setPreferredContactTime(dto.getPreferredContactTime());


		if (dto.getPassengers() != null) {
			for (PassengerDTO pdto : dto.getPassengers()) {
				String rawName = pdto.getName();
				if (rawName == null || rawName.trim().isEmpty()) {
					throw new IllegalArgumentException("Passenger name is required");
				}
				Passenger p = new Passenger();
				p.setName(rawName.trim()); // trim whitespace
				p.setAge(pdto.getAge());
				if (pdto.getGender() != null) {
					try {
						p.setGender(Gender.valueOf(pdto.getGender().toUpperCase()));
					} catch (Exception ignored) {
					}
				}
				p.setInquiry(inquiry);
				inquiry.getPassengers().add(p);
			}
		}

		Inquiry saved = inquiryRepo.save(inquiry);

		return toResponseDTO(saved);

	}

	// Add passengers to existing inquiry

	public InquiryResponseDTO addPassengerToInquiry(String email, Long inquiryId, List<PassengerDTO> passengers) {

		Inquiry inquiry = inquiryRepo.findById(inquiryId)

				.orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));

		if (inquiry.getUser() == null || !inquiry.getUser().getEmail().equalsIgnoreCase(email)) {

			throw new AccessDeniedException("You cannot modify someone else's inquiry");

		}

		for (PassengerDTO pdto : passengers) {

			Passenger p = new Passenger();

			p.setName(pdto.getName());

			p.setAge(pdto.getAge());

			if (pdto.getGender() != null) {

				try {

					p.setGender(Gender.valueOf(pdto.getGender().toUpperCase()));

				} catch (Exception ignored) {
				}

			}

			p.setInquiry(inquiry);

			inquiry.getPassengers().add(p);

		}

		Inquiry saved = inquiryRepo.save(inquiry);

		return toResponseDTO(saved);

	}


	@Override
	public List<InquiryResponseDTO> getInquiriesForUser(String email) {
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));

		List<Inquiry> list = inquiryRepo.findByUser_UserId(user.getUserId()); // fetches passengers + flight
		return list.stream().map(this::toResponseDTO).collect(Collectors.toList());
	}

	
	@Override
	public List<InquiryResponseDTO> getAllInquiries() {
		List<Inquiry> list = inquiryRepo.findAllWithPassengersAndFlight();
		return list.stream().map(this::toResponseDTO).collect(Collectors.toList());
	}

	// Update status

//	public InquiryResponseDTO updateInquiryStatus(Long inquiryId, String status, String email) {
//
//		Inquiry inquiry = inquiryRepo.findById(inquiryId)
//
//				.orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));
//
//		inquiry.setStatus(InquiryStatus.valueOf(status.toUpperCase()));
//
//		Inquiry saved = inquiryRepo.save(inquiry);
//
//		return toResponseDTO(saved);
//
//	}
	
	/**
	 * Update inquiry (owner only) — call from controller PUT /api/inquiries/{inquiryId}
	 */
	public InquiryResponseDTO updateInquiry(Long inquiryId, InquiryRequestDTO dto, String email) {
	    Inquiry inquiry = inquiryRepo.findById(inquiryId)
	            .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));
	 
	    // only owner can update (controller already passes username/email)
	    if (inquiry.getUser() == null || !inquiry.getUser().getEmail().equalsIgnoreCase(email)) {
	        throw new AccessDeniedException("You cannot edit someone else's inquiry");
	    }
	 
	    // map fields from DTO -> entity (null checks optional)
	    if (dto.getBookingOptions() != null) {
	        // set enum safely
	        inquiry.setBookingType(BookingOption.valueOf(dto.getBookingOptions().toUpperCase()));
	    }
	    if (dto.getDepartureDate() != null) inquiry.setDepartureDate(dto.getDepartureDate());
	    inquiry.setReturnDate(dto.getReturnDate()); // may be null for ONE_WAY
	    inquiry.setPassengerCount(dto.getPassengerCount());
	    inquiry.setContactNumber(dto.getContactNumber());
	    inquiry.setPreferredContactTime(dto.getPreferredContactTime());
	    inquiry.setEmail(dto.getEmail());
	    // if flightId changed (optional) update flight link
	    if (dto.getFlightId() != null) {
	        Flight flight = flightRepo.findById(dto.getFlightId())
	                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + dto.getFlightId()));
	        inquiry.setFlight(flight);
	    }
	 
	    // NOTE: we do NOT automatically replace passengers here — use add-passengers endpoint for that,
	    // but if you want to overwrite passengers you can remove existing and add new ones here.
	 
	    Inquiry saved = inquiryRepo.save(inquiry);
	    return toResponseDTO(saved);
	}
	  

	@Override
	public InquiryResponseDTO findByIdDTO(Long inquiryId) {
		Inquiry in = inquiryRepo.findByIdWithPassengersAndFlight(inquiryId)
				.orElseThrow(() -> new ResourceNotFoundException("Inquiry not found: " + inquiryId));
		return toResponseDTO(in);
	}

	// Delete (owner or admin)
	@Override
	public void deleteInquiry(Long inquiryId, String email) {
		Inquiry inquiry = inquiryRepo.findById(inquiryId)
				.orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with id: " + inquiryId));

		// Get current authentication from SecurityContext
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		boolean isAdmin = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority)
				.anyMatch(role -> role.equals("ROLE_ADMIN"));

		String inquiryOwnerEmail = inquiry.getUser().getEmail();

		// Allow if the requester is the owner OR has ROLE_ADMIN
		if (!inquiryOwnerEmail.equalsIgnoreCase(email) && !isAdmin) {
			throw new AccessDeniedException("You cannot delete someone else's inquiry");
		}

		inquiryRepo.delete(inquiry);
		System.out.println("Inquiry " + inquiryId + " deleted successfully by " + email);
	}


	private InquiryResponseDTO toResponseDTO(Inquiry in) {
		InquiryResponseDTO r = new InquiryResponseDTO();
		r.setInquiryId(in.getInquiryId());
		r.setUserId(in.getUser() != null ? in.getUser().getUserId() : null);

		if (in.getFlight() != null) {
			r.setFlightId(in.getFlight().getFlightId());
			r.setAirline(in.getFlight().getAirline());
			r.setDepartureLocation(in.getFlight().getDepartureLocation());
			r.setArrivalLocation(in.getFlight().getArrivalLocation());
		} else {
			r.setFlightId(null);
		}

		r.setBookingOptions(in.getBookingOption() != null ? in.getBookingOption().name() : null);
		r.setDepartureDate(in.getDepartureDate());
		r.setReturnDate(in.getReturnDate());
		r.setPassengerCount(in.getPassengerCount());
		r.setContactNumber(in.getContactNumber());
		r.setEmail(in.getEmail());
		r.setPreferredContactTime(in.getPreferredContactTime());
		r.setStatus(in.getStatus());
		r.setCreatedAt(in.getCreatedAt());

		if (in.getPassengers() != null && !in.getPassengers().isEmpty()) {
			List<PassengerDTO> pd = in.getPassengers().stream().map(p -> {
				PassengerDTO pp = new PassengerDTO();
				pp.setName(p.getName());
				pp.setAge(p.getAge());
				pp.setGender(p.getGender() != null ? p.getGender().name() : null);
				return pp;
			}).collect(Collectors.toList());
			r.setPassengers(pd);
		}

		return r;
	}

}
