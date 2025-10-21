//package com.ey.Repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import com.ey.entity.Inquiry;
//import com.ey.entity.Passenger;
//import com.ey.entity.User;
//
//public interface InquiryRepository extends JpaRepository<Inquiry,Long>{
//List<Passenger> findByInquiryId(Long inquiryId);
//List<Inquiry> findByUser_UserId(Long userId);
//List<Inquiry> findByUser_Email(String email);
//List<Inquiry> findByUser(User user);
//
//}
package com.ey.Repository;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
 
import com.ey.entity.Inquiry;
import com.ey.entity.Passenger;
import com.ey.entity.User;
 
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
 
    List<Passenger> findByInquiryId(Long inquiryId);
 
    // fetch flight + passengers for a user's inquiries
    @Query("SELECT DISTINCT i FROM Inquiry i "
         + "LEFT JOIN FETCH i.passengers p "
         + "LEFT JOIN FETCH i.flight f "
         + "WHERE i.user.userId = :userId")
    List<Inquiry> findByUser_UserId(@Param("userId") Long userId);
 
    // fetch all inquiries with flight + passengers (admin)
    @Query("SELECT DISTINCT i FROM Inquiry i "
         + "LEFT JOIN FETCH i.passengers p "
         + "LEFT JOIN FETCH i.flight f")
    List<Inquiry> findAllWithPassengersAndFlight();
 
    // fetch single inquiry with flight + passengers
    @Query("SELECT i FROM Inquiry i "
         + "LEFT JOIN FETCH i.passengers p "
         + "LEFT JOIN FETCH i.flight f "
         + "WHERE i.inquiryId = :inquiryId")
    Optional<Inquiry> findByIdWithPassengersAndFlight(@Param("inquiryId") Long inquiryId);
 
    // keep legacy helpers (optional)
    List<Inquiry> findByUser_Email(String email);
    List<Inquiry> findByUser(User user);
}
 