package com.ey.service;

import java.util.List;
import java.util.Optional;

import com.ey.entity.Inquiry;

public interface InquiryService {
void deleteInquiry(Long inquiryId);
List<Inquiry> getAllInquiries();
Inquiry getInquiryById(Long inquiryId);
Inquiry createInquiry(Inquiry inquiry);
Inquiry updateInquiry(Long inquiryId,Inquiry inquiry);

}