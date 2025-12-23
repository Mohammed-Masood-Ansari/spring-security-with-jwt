package com.tcs.spring_boot_mapping.one_to_one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.spring_boot_mapping.one_to_one.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {

}
