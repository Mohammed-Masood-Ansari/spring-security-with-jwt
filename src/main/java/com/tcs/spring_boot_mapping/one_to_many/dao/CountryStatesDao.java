package com.tcs.spring_boot_mapping.one_to_many.dao;

import org.springframework.stereotype.Repository;

import com.tcs.spring_boot_mapping.one_to_many.entity.Country;
import com.tcs.spring_boot_mapping.one_to_many.repository.CountryRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CountryStatesDao {

	private final CountryRepository countryRepository;
	
	
	
	public CountryStatesDao(CountryRepository countryRepository) {
		super();
		this.countryRepository = countryRepository;
	}



	public Country saveCountryStatesDao(Country country) {
		return countryRepository.saveAndFlush(country);
	}
	
}
