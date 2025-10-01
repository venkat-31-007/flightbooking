package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Passenger;
import com.ey.service.PassengerService;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {
@Autowired
private PassengerService passengerService;
@PostMapping
public Passenger createPassenger(@RequestBody Passenger passenger) {
	return passengerService.createPassenger(passenger);
}
@GetMapping
public List<Passenger> getAllPassengers(){
	return passengerService.getAllPassengers();
}
@GetMapping("/{id}")
public Passenger getPassengerById(@PathVariable Long id) {
	return passengerService.getPassengerById(id);
}
@PutMapping("/{id}")
public Passenger updatePassenger(@PathVariable Long id,@RequestBody Passenger passenger) {
	return passengerService.updatePassenger(id, passenger);
}
@DeleteMapping("/{id}")
public void deletePassenger(@PathVariable Long id) {
	passengerService.deletePassenger(id);
}
}
