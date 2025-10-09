package com.ey.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Inquiry;
import com.ey.entity.Passenger;
import com.ey.entity.User;

public interface InquiryRepository extends JpaRepository<Inquiry,Long>{
List<Passenger> findByInquiryId(Long inquiryId);
List<Inquiry> findByUser_UserId(Long userId);
List<Inquiry> findByUser_Email(String email);
List<Inquiry> findByUser(User user);
}
