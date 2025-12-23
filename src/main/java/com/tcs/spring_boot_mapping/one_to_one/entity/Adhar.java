package com.tcs.spring_boot_mapping.one_to_one.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Adhar {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, 
	generator = "adhar")
	@SequenceGenerator(name = "adhar",
	sequenceName = "adhar_seq"
	,allocationSize = 1
	,initialValue =1009765432)
	private long adharNumber;
	
	private String fatherName;
	
	private String address;
	
	private LocalDate  dob;
	
	@OneToOne(mappedBy = "adhar",fetch = FetchType.LAZY)
	@JsonIgnore
	@ToString.Exclude
	private Person person;
}
