package com.ey.entity;

import com.ey.enums.Gender;

import jakarta.persistence.*;

@Entity
@Table(name="passengers")
public class Passenger {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
@ManyToOne(fetch=FetchType.LAZY,optional=false)
@JoinColumn(name="inquiry_id")
private Inquiry inquiry;
private String name;
private int age;
@Enumerated(EnumType.STRING)
private Gender gender;

public Passenger() {
	super();
}

public Passenger(Long id, Inquiry inquiry, String name, int age, Gender gender) {
	super();
	this.id = id;
	this.inquiry = inquiry;
	this.name = name;
	this.age = age;
	this.gender = gender;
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

}
