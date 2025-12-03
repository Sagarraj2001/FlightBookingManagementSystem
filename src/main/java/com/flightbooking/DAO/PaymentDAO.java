package com.flightbooking.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.Payment;
import com.flightbooking.Repository.PaymentRepository;

@Repository
public class PaymentDAO {
	@Autowired
	private PaymentRepository paymentRepo;
	
	public Payment savePayment(Payment payment) {
		return paymentRepo.save(payment);
	}
	
	public List<Payment> getAllPayment(){
		return paymentRepo.findAll();
	}
	
	public Optional<Payment> getPaymentById(Long id){
		return paymentRepo.findById(id);
	}
	
	public List<Payment> getPaymentByStatus(String status){
		return paymentRepo.findByStatus(status);
	}
	
	public List<Payment> getPaymentByAmountGreaterThan(double amount){
		return paymentRepo.findByAmountGreaterThan(amount);
	}
	
	public List<Payment> getPaymentByMode(String mode){
		return paymentRepo.findByMode(mode);
	}
	
	public Page<Payment> getPaymentByPaginationAndSorting(int pageNo,int pageSize,String field){
		return paymentRepo.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
}
