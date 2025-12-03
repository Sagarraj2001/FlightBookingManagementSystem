package com.flightbooking.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.Flight;
import com.flightbooking.Repository.FlightRepository;

@Repository
public class FlightDAO {

	@Autowired
	private FlightRepository flightRepo;

	public Flight saveFlight(Flight flight) {
		return flightRepo.save(flight);
	}

	public List<Flight> getAllFlights() {
		return flightRepo.findAll();
	}

	public Optional<Flight> getFlightId(Long id) {
		return flightRepo.findById(id);
	}

	public List<Flight> getFlightBySourceAndDestination(String source, String destination) {
		return flightRepo.findBySourceAndDestination(source, destination);
	}

	public List<Flight> getByAirlines(String airline) {
		return flightRepo.findByAirline(airline);
	}

	public void deleteFlight(Flight flight) {
		flightRepo.delete(flight);
	}
	
	public Page<Flight> getFlightByPaginationAndSorting(int pageNo,int pageSize,String field){
		return flightRepo.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}

}
