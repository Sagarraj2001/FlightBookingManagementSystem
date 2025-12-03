package com.flightbooking.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.Passenger;
import com.flightbooking.Repository.PassengerRepository;

@Repository
public class PassengerDAO {

	@Autowired
	private PassengerRepository passengerRepo;
	
	public Passenger savePassenger(Passenger passenger) {
		return passengerRepo.save(passenger);
	}
	
	public List<Passenger> getAllPassenger(){
		return passengerRepo.findAll();
	}
	
	public Optional<Passenger> getById(Long id){
		return passengerRepo.findById(id);
	}
	
	public Optional<Passenger> getByContact(Long contactNo){
		return passengerRepo.findByContactNo(contactNo);
	}
	
	public Page<Passenger> getByPaginationAndSorting(int pageNo,int pageSize,String field){
		return passengerRepo.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
}
