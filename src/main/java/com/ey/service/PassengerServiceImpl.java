package com.ey.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.Repository.PassengerRepository;
import com.ey.entity.Passenger;

@Service
public class PassengerServiceImpl implements PassengerService{
@Autowired
private PassengerRepository passengerRepo;
	

	@Override
	public Passenger updatePassenger(Long id, Passenger passenger) {
		passenger.setId(id);
		return passengerRepo.save(passenger);
	}

	

	@Override
	public void deletePassenger(Long id) {
		passengerRepo.deleteById(id);
		
	}

	@Override
	public List<Passenger> getAllPassengers() {
		return passengerRepo.findAll();
	}

	@Override
	public Passenger getPassengerById(Long id) {
		Optional<Passenger> passenger=passengerRepo.findById(id);
		return passenger.orElse(null);
	}

	@Override
	public Passenger createPassenger(Passenger passenger) {
		return passengerRepo.save(passenger);
	}

}
