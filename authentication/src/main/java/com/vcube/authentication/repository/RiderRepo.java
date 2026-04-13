package com.vcube.authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.authentication.model.Rider;

public interface RiderRepo extends JpaRepository<Rider, Long> {

	Rider findByEmail(String email);

}
