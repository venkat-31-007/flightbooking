package com.ey.service;

import java.util.List;
import com.ey.dto.InquiryRequestDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Inquiry;

public interface InquiryService {
Inquiry createInquiryWithPassengers(String username,InquiryRequestDTO dto);
Inquiry addPassengerToInquiry(String username,Long inquiryId,List<PassengerDTO> passengers);
List<Inquiry> getInquiriesForUser(String username); 
List<Inquiry> getAllInquiries();
Inquiry updateInquiryStatus(Long inquiryId,String status,String usernsame);
Inquiry findById(Long inquiryId);
void deleteInquiry(Long inquiryId,String username);
}