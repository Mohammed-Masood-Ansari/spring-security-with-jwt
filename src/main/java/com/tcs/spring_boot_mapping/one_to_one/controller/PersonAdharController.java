package com.tcs.spring_boot_mapping.one_to_one.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_boot_mapping.one_to_one.dao.PersonAdharDao;
import com.tcs.spring_boot_mapping.one_to_one.entity.Person;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class PersonAdharController {

	private final PersonAdharDao personAdharDao;
	
	
	public PersonAdharController(PersonAdharDao personAdharDao) {
		super();
		this.personAdharDao = personAdharDao;
	}

	@PostMapping("/savePersonAdhar")
	public Person savePersonDao(@RequestBody Person person) {
		return personAdharDao.savePersonDao(person);
	}
	
	@GetMapping(value = "/getPersonById/{personId}")
	public Person getPersonByIdDao(@PathVariable
			(name = "personId") Integer personId) {
		
		Person person=personAdharDao.getPersonByIdDao(personId);
		
		return person;
	}
}
