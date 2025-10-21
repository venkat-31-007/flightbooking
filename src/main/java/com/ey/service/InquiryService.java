package com.ey.service;

import java.util.List;

import com.ey.dto.InquiryRequestDTO;
import com.ey.dto.InquiryResponseDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Inquiry;

public interface InquiryService {
InquiryResponseDTO createInquiryWithPassengers(String email,InquiryRequestDTO dto);
InquiryResponseDTO addPassengerToInquiry(String email,Long inquiryId,List<PassengerDTO> passengers);
List<InquiryResponseDTO> getInquiriesForUser(String email); 
List<InquiryResponseDTO> getAllInquiries();
InquiryResponseDTO updateInquiry(Long inquiryId, InquiryRequestDTO dto, String email);
InquiryResponseDTO findByIdDTO(Long inquiryId);
void deleteInquiry(Long inquiryId,String email);
}