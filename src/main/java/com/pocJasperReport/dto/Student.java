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

}
