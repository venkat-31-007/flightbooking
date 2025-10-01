package com.ey.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Flight;
@Repository
public interface FlightRepository extends JpaRepository<Flight,Long>{
List<Flight> findByDepartureLocationAndArrivalLocationAndDepartureTimeAndSeatsAvailableGreaterThanEqual
(String departureLocation,String arrivalLocation,LocalDateTime departureTime,int seatsAvailable);
}
