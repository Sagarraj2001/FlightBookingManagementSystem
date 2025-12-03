package com.flightbooking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.PaymentDAO;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Payment;
import com.flightbooking.Exception.NoRecordFoundException;

@Service
public class PaymentService {

	@Autowired
	private PaymentDAO paymentDao;
	
	public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment){
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		Payment savePayment=paymentDao.savePayment(payment);
		if(savePayment!=null) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Payment Record is saved");
			response.setData(savePayment);
			return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.CREATED);
		}
		else {
			return new ResponseEntity<ResponseStructure<Payment>>(HttpStatus.NO_CONTENT);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments(){
	    ResponseStructure<List<Payment>> response = new ResponseStructure<>();
	    List<Payment> allPayments = paymentDao.getAllPayment();
	    if(!allPayments.isEmpty()) {
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Payment Records fetched successfully");
	        response.setData(allPayments);
	        return new ResponseEntity<>(response,HttpStatus.OK);
	    }
	    throw new NoRecordFoundException("No payments available");
	}

	
	public ResponseEntity<ResponseStructure<Optional<Payment>>> getPaymentById(Long id){
		ResponseStructure<Optional<Payment>> response=new ResponseStructure<Optional<Payment>>();
		Optional<Payment> option=paymentDao.getPaymentById(id);
		if(option.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment Record is Fetched with id : "+id);
			response.setData(option);
			return new ResponseEntity<ResponseStructure<Optional<Payment>>>(response,HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable");
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentsByStatus(String status){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		List<Payment> allPayments=paymentDao.getPaymentByStatus(status);
		if(!allPayments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment Records are Fetched Based on Status : "+status);
			response.setData(allPayments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable");
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(double amount){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		List<Payment> allPayments=paymentDao.getPaymentByAmountGreaterThan(amount);
		if(!allPayments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment Records are Fetched Based on the Amount is Greater Than : "+amount);
			response.setData(allPayments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable");
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(String mode){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		List<Payment> allPayments=paymentDao.getPaymentByMode(mode);
		if(!allPayments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment Records are Fetched Based on Payment Mode : "+mode);
			response.setData(allPayments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable");
	}
	
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Long id, String status) {
		ResponseStructure<Payment> response = new ResponseStructure<>();

		Optional<Payment> optional = paymentDao.getPaymentById(id);
		if (optional.isPresent()) {
			Payment existingPayment = optional.get();
			existingPayment.setStatus(status);
			Payment updatedPayment = paymentDao.savePayment(existingPayment); 
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking updated successfully");
			response.setData(updatedPayment);
			return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("Booking not found with ID: " + id);
	}
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPagingAndSorting(int pageNo,int pageSize,String field){
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
		Page<Payment> getPayment=paymentDao.getPaymentByPaginationAndSorting(pageNo, pageSize, field);
		if(!getPayment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment Details Based On Pagination and Sorting");
			response.setData(getPayment);
			return new ResponseEntity<ResponseStructure<Page<Payment>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data Available!!!!!!!!!!" );
	}
	
}
