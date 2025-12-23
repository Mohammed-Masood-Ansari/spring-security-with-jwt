package com.tcs.spring_boot_mapping.one_to_many.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.spring_boot_mapping.one_to_many.entity.State;

public interface StateRepository extends JpaRepository<State, Integer> {

}
