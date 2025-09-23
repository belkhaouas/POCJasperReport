package com.pocJasperReport.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class Student {

	private long id;
	private String firstName;
	private String lastName;
	private String street;
	private String city;
	private Double result;

	public Student(long id, String firstName, String street, String lastName, String city) {
		this.id = id;
		this.firstName = firstName;
		this.street = street;
		this.lastName = lastName;
		this.city = city;
	}
}
