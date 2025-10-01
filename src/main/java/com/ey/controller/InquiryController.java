package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Inquiry;
import com.ey.service.InquiryService;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {
@Autowired
private InquiryService inquiryService;

@PostMapping
public Inquiry createInquiry(@RequestBody Inquiry inquiry)
{
	return inquiryService.createInquiry(inquiry);
}
@GetMapping
public List<Inquiry> getAllInquiries(){
	return inquiryService.getAllInquiries();
}
@GetMapping("/{inquiryId}")
public Inquiry getInquiryById(@PathVariable Long inquiryId){
	return inquiryService.getInquiryById(inquiryId);
}
@PutMapping("/{inquiryId}")
public Inquiry updateInquiry(@PathVariable Long inquiryId,@RequestBody Inquiry inquiry) {
	return inquiryService.updateInquiry(inquiryId, inquiry);
}
@DeleteMapping("/{inquiryId}")
public void deleteInquiry(@PathVariable Long inquiryId) {
	inquiryService.deleteInquiry(inquiryId);
}
}
