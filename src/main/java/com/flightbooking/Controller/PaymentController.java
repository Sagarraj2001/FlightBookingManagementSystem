package com.flightbooking.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Payment;
import com.flightbooking.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment){
		return paymentService.savePayment(payment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments(){
		return paymentService.getAllPayments();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Payment>>> getPaymentById(@PathVariable Long id){
		return paymentService.getPaymentById(id);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentsByStatus(@PathVariable String status){
		return paymentService.getPaymentsByStatus(status);
	}
	
	@GetMapping("/mode/{mode}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentsByMode(@PathVariable String mode){
		return paymentService.getPaymentByMode(mode);
	}
	
	@GetMapping("/amountGreaterThan/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(@PathVariable double amount){
		return paymentService.getPaymentByAmountGreaterThan(amount);
	}
	@PutMapping("/updateStatus/{id}")
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(@PathVariable Long id,
			@RequestBody Payment payment) {
		return paymentService.updatePaymentStatus(id, payment.getStatus());
	}
	
	@GetMapping("/paging/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentrByPagingAndSorting(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field){
		return paymentService.getPaymentByPagingAndSorting(pageNo, pageSize, field);
	}
}
