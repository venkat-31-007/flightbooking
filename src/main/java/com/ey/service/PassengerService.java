package com.ey.service;

import java.util.List;
import java.util.Optional;

import com.ey.entity.Passenger;

public interface PassengerService {
	List<Passenger> getAllPassengers();

	Passenger getPassengerById(Long id);

	Passenger createPassenger(Passenger passenger);

	Passenger updatePassenger(Long id, Passenger passenger);

	void deletePassenger(Long id);

}
