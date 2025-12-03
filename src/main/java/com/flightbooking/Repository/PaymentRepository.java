package com.flightbooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	public List<Payment> findByStatus(String status);
	public List<Payment> findByAmountGreaterThan(double amount);
	public List<Payment> findByMode(String mode);
	
}
