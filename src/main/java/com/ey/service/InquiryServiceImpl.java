package com.ey.service;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ey.Repository.FlightRepository;
import com.ey.Repository.InquiryRepository;
import com.ey.Repository.PassengerRepository;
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
public class InquiryServiceImpl implements InquiryService {
	@Autowired
	private InquiryRepository inquiryRepo;
	@Autowired
	private FlightRepository flightRepo;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private PassengerRepository passengerRepo;

	@Override
	public Inquiry createInquiryWithPassengers(String username, InquiryRequestDTO dto) {
		User user = userRepo.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
		Flight flight = flightRepo.findById(dto.getFlightId())
				.orElseThrow(() -> new ResourceNotFoundException("Flight not found:" + dto.getFlightId()));
		if (flight.getSeatsAvailable() < dto.getPassengerCount()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"No enough seats available");
		}
		Inquiry inquiry = new Inquiry();
		inquiry.setUser(user);
		inquiry.setFlight(flight);
		inquiry.setStatus(InquiryStatus.PENDING);
		inquiry.setPassengerCount(dto.getPassengerCount());
		inquiry.setBookingType(BookingOption.valueOf(dto.getBookingOptions()));
		inquiry.setDepartureDate(dto.getDepartureDate());
		inquiry.setReturnDate(dto.getReturnDate());
		inquiry.setEmail(dto.getEmail());
		inquiry.setContactNumber(dto.getContactNumber());
		inquiry.setPreferredContactTime(dto.getPreferredContactTime());
		if (dto.getPassengers() != null && !dto.getPassengers().isEmpty()) {
			if (dto.getPassengers().size() != dto.getPassengerCount()) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"passenger size must equal passengerCount");
			}
			List<Passenger> passengers=dto.getPassengers().stream().map(pd->{
				Passenger p=new Passenger();
				p.setName(pd.getName());
				p.setAge(pd.getAge());
				p.setGender(Gender.valueOf(pd.getGender()));
				p.setInquiry(inquiry);
				return p;
			}).collect(Collectors.toList());
		}
		
		return inquiryRepo.save(inquiry);
	}

	@Override
	public Inquiry addPassengerToInquiry(String username, Long inquiryId, List<PassengerDTO> passengers) {
		Inquiry inquiry=inquiryRepo.findById(inquiryId).orElseThrow(()->new ResourceNotFoundException("Inquiry not found by id: "+inquiryId));
		if(!inquiry.getUser().getUsername().equals(username)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"You are not the owner of this inquiry");
		}
		for(PassengerDTO pd : passengers) {
			Passenger p=new Passenger();
			p.setName(pd.getName());
			p.setAge(pd.getAge());
			p.setGender(Gender.valueOf(pd.getGender()));
			p.setInquiry(inquiry);
			inquiry.addPassenger(p);
		}
		inquiry.setPassengerCount(inquiry.getPassengers().size());
		return inquiryRepo.save(inquiry);
	}

	@Override
	public List<Inquiry> getInquiriesForUser(String username) {
		User user = userRepo.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		return inquiryRepo.findByUser(user);
	}

	@Override
	public List<Inquiry> getAllInquiries() {
		return inquiryRepo.findAll();
	}

	@Override
	public Inquiry updateInquiryStatus(Long inquiryId, String status, String usernsame) {
		Inquiry inquiry=inquiryRepo.findById(inquiryId).orElseThrow(()->new ResourceNotFoundException("Inquiry not found with id: "+inquiryId));
		try {
			inquiry.setStatus(InquiryStatus.valueOf(status));
		}
		catch(Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid status: "+status);
		}
		return inquiryRepo.save(inquiry);
	}

	@Override
	public Inquiry findById(Long inquiryId) {
		return inquiryRepo.findById(inquiryId).orElseThrow(()->
		new ResourceNotFoundException("Inquiry not found by id: "+inquiryId));
	}

	@Override
	public void deleteInquiry(Long inquiryId, String username) {
		Inquiry inquiry=inquiryRepo.findById(inquiryId).orElseThrow(()->new ResourceNotFoundException("Inquiry not found with id: "+inquiryId));
		inquiryRepo.delete(inquiry);

	}

	

}
