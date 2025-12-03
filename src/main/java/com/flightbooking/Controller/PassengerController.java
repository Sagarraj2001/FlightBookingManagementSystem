package com.flightbooking.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Passenger;
import com.flightbooking.Service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
	@Autowired
	private PassengerService passengerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> savePassenger(@RequestBody Passenger passenger){
		return passengerService.savePassenger(passenger);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(){
		return passengerService.getAllPassenger();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Passenger>>> getPassengerById(@PathVariable Long id) {
		return passengerService.getPassengerById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(@RequestBody Passenger passenger){
		return passengerService.updatePassenger(passenger);
	}
	
	@GetMapping("/contact/{contactNo}")
	public ResponseEntity<ResponseStructure<Optional<Passenger>>> getPassengerByContactNo(@PathVariable Long contactNo) {
		return passengerService.getPassengerByContact(contactNo);
	}
	
	@GetMapping("/paging/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPagingAndSorting(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field){
		return passengerService.getPassengerByPagingAndSorting(pageNo, pageSize, field);
	}
	
}
