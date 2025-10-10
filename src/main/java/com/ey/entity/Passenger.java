package com.ey.entity;

import com.ey.enums.Gender;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "passengers")
public class Passenger {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "inquiry_id")
	@JsonBackReference(value = "inquiry-passenger")
	private Inquiry inquiry;
	private String name;
	private int age;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	@ManyToOne(fetch = FetchType.LAZY, optional = true)
	@JoinColumn(name = "booking_id", nullable = true)
	@JsonBackReference
	private Booking booking;

	public Passenger() {
		super();
	}

	public Passenger(Long id, Inquiry inquiry, String name, int age, Gender gender, Booking booking) {
		super();
		this.id = id;
		this.inquiry = inquiry;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.booking = booking;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Inquiry getInquiry() {
		return inquiry;
	}

	public void setInquiry(Inquiry inquiry) {
		this.inquiry = inquiry;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

}
