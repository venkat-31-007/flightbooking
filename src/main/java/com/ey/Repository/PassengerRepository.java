package com.ey.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger,Long>{
List<Passenger> findByInquiry_InquiryId(Long inquiryId);
}
