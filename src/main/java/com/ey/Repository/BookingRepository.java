package com.ey.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Booking;
import com.ey.entity.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
List<Booking> findByUser_UserId(Long userId);
List<Booking> findByUser(User user);
}
