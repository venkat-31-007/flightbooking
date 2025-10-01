package com.ey.dto;

import java.time.LocalDateTime;

public class FlightDTO {
private Long flightId;
private String airline;
private String departureLocation;
private String arrivalLocation;
private LocalDateTime departureTime;
private LocalDateTime arrivalTime;
private double price;
private String duration;
private int seatsAvailable;
private double rating;
public Long getFlightId() {
	return flightId;
}
public void setFlightId(Long flightId) {
	this.flightId = flightId;
}
public String getAirline() {
	return airline;
}
public void setAirline(String airline) {
	this.airline = airline;
}
public String getDepartureLocation() {
	return departureLocation;
}
public void setDepartureLocation(String departureLocation) {
	this.departureLocation = departureLocation;
}
public String getArrivalLocation() {
	return arrivalLocation;
}
public void setArrivalLocation(String arrivalLocation) {
	this.arrivalLocation = arrivalLocation;
}
public LocalDateTime getDepartureTime() {
	return departureTime;
}
public void setDepartureTime(LocalDateTime departureTime) {
	this.departureTime = departureTime;
}
public LocalDateTime getArrivalTime() {
	return arrivalTime;
}
public void setArrivalTime(LocalDateTime arrivalTime) {
	this.arrivalTime = arrivalTime;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public String getDuration() {
	return duration;
}
public void setDuration(String duration) {
	this.duration = duration;
}
public int getSeatsAvailable() {
	return seatsAvailable;
}
public void setSeatsAvailable(int seatsAvailable) {
	this.seatsAvailable = seatsAvailable;
}
public double getRating() {
	return rating;
}
public void setRating(double rating) {
	this.rating = rating;
}

}
