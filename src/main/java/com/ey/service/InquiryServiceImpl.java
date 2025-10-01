package com.ey.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.Repository.InquiryRepository;
import com.ey.entity.Inquiry;
@Service
public class InquiryServiceImpl implements InquiryService{
@Autowired
private InquiryRepository inquiryRepo;
	

	@Override
	public Inquiry updateInquiry(Long inquiryId, Inquiry inquiry) {
	inquiry.setInquiryId(inquiryId);
	return inquiryRepo.save(inquiry);
	}
	@Override
	public List<Inquiry> getAllInquiries() {
		return inquiryRepo.findAll();
	}

	@Override
	public void deleteInquiry(Long inquiryId) {
		inquiryRepo.deleteById(inquiryId);
	}



	@Override
	public Inquiry getInquiryById(Long inquiryId) {
		Optional<Inquiry> inquiry=inquiryRepo.findById(inquiryId);
		return inquiry.orElse(null);
	}



	@Override
	public Inquiry createInquiry(Inquiry inquiry) {
		return inquiryRepo.save(inquiry);
	}

}
