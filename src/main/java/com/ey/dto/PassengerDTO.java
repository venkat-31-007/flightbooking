package com.ey.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class PassengerDTO {
	@NotBlank(message="Passenger name is required")
private String name;
	@Min(value=0,message="Age must be not negative")
private int age;
	@NotBlank(message="Passenger gender is required")
private String gender;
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
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}

}
