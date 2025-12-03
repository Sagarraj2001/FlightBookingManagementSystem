package com.flightbooking.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Flight;
import com.flightbooking.Service.FlightService;

@RestController
@RequestMapping("/flight")
public class FlightController {

	@Autowired
	private FlightService flightService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> saveFlight(@RequestBody Flight flight){
		return flightService.saveFlight(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		return flightService.getAllFlights();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Flight>>> getFlightById(@PathVariable Long id){
		return flightService.getFlightById(id);
	}
	
	
	@GetMapping("/sourceDestination/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(@PathVariable String source,@PathVariable String destination){		
		return flightService.getFlightBySourceAndDestination(source, destination);
	}
	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirlines(@PathVariable String airline){		
		return flightService.getFlightByAirlines(airline);
	}
	
	@PutMapping
	public  ResponseEntity<ResponseStructure<Flight>> UpdateFlightBy(@RequestBody Flight flight){
		return flightService.updateFlight(flight);
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<ResponseStructure<Flight>> deleteFlightById(@PathVariable Long id){
		return flightService.deleteFlightById(id);
	}
	
	@GetMapping("/paging/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Flight>>> getBookingByPagingAndSorting(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field){
		return flightService.getFlightByPaginationAndSorting(pageNo, pageSize, field);
	}
}
