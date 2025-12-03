package com.flightbooking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.Entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

	public Optional<Passenger> findByContactNo(Long contactNo);
}
