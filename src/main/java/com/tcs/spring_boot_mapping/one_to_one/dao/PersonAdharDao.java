package com.tcs.spring_boot_mapping.one_to_one.dao;

import org.springframework.stereotype.Repository;

import com.tcs.spring_boot_mapping.one_to_one.entity.Person;
import com.tcs.spring_boot_mapping.one_to_one.repository.PersonRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class PersonAdharDao {

	
	private final PersonRepository personRepository;
	
	
	
	public PersonAdharDao(PersonRepository personRepository) {
		super();
		this.personRepository = personRepository;
	}


	public Person savePersonDao(Person person) {
		return personRepository.save(person);
	}
	
	
	public Person getPersonByIdDao(Integer personId) {
		return personRepository.findById(personId).orElseThrow(()->
		new RuntimeException("Person Not Found"));
	}
}
