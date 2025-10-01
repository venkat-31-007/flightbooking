package com.ey.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger,Long>{

}
