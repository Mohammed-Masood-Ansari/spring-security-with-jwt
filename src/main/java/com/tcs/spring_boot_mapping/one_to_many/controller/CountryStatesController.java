package com.tcs.spring_boot_mapping.one_to_many.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_boot_mapping.one_to_many.dao.CountryStatesDao;
import com.tcs.spring_boot_mapping.one_to_many.entity.Country;
import com.tcs.spring_boot_mapping.one_to_many.entity.State;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/country-states")
public class CountryStatesController {

	
	private final CountryStatesDao countryStatesDao;
	
	
	
	public CountryStatesController(CountryStatesDao countryStatesDao) {
		super();
		this.countryStatesDao = countryStatesDao;
	}



	@PostMapping("/save")
	public Country saveCountryStatesController(@RequestBody Country country) {
		
		
     country.getStates()
     .forEach(a->a.setCountry(country));
		
		
		
		return countryStatesDao.saveCountryStatesDao(country);
	}
}
