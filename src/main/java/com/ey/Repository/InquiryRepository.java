package com.ey.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Inquiry;

public interface InquiryRepository extends JpaRepository<Inquiry,Long>{

}
