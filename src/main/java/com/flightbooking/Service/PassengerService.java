package com.flightbooking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.PassengerDAO;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Passenger;
import com.flightbooking.Exception.NoRecordFoundException;

@Service
public class PassengerService {

	@Autowired
	private PassengerDAO passengerDao;

	public ResponseEntity<ResponseStructure<Passenger>> savePassenger(Passenger passenger) {
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Passenger savePassenger = passengerDao.savePassenger(passenger);
		if (savePassenger != null) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Passenger Details Saved Successfully");
			response.setData(savePassenger);
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.CREATED);
		}
		return new ResponseEntity<ResponseStructure<Passenger>>(HttpStatus.NO_CONTENT);
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger() {
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> allPassenger = passengerDao.getAllPassenger();
		if (!allPassenger.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger Details Fetched Successfully");
			response.setData(allPassenger);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data Available!!!!!!!!!!");
	}

	public ResponseEntity<ResponseStructure<Optional<Passenger>>> getPassengerById(Long id) {
		ResponseStructure<Optional<Passenger>> response = new ResponseStructure<Optional<Passenger>>();
		Optional<Passenger> option = passengerDao.getById(id);
		if (option.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger Details is Based on id : " + id);
			response.setData(option);
			return new ResponseEntity<ResponseStructure<Optional<Passenger>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data Available!!!!!!!!!! with id : " + id);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger) {
	    ResponseStructure<Passenger> response = new ResponseStructure<>();
	    Optional<Passenger> optional = passengerDao.getById(passenger.getId());
	    if (optional.isPresent()) {
	        Passenger existingPassenger = optional.get();
	        existingPassenger.setName(passenger.getName());
	        existingPassenger.setAge(passenger.getAge());
	        existingPassenger.setGender(passenger.getGender());
	        existingPassenger.setSeatNumber(passenger.getSeatNumber());
	        existingPassenger.setContactNo(passenger.getContactNo());
	        Passenger updatedPassenger = passengerDao.savePassenger(existingPassenger);
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Passenger details updated successfully.");
	        response.setData(updatedPassenger);
	        return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);
	    }

	    throw new NoRecordFoundException("Passenger not found with ID: " + passenger.getId());
	}

	
	public ResponseEntity<ResponseStructure<Optional<Passenger>>> getPassengerByContact(Long contactNo){
		ResponseStructure<Optional<Passenger>> response = new ResponseStructure<Optional<Passenger>>();
		Optional<Passenger> option = passengerDao.getByContact(contactNo);
		if (option.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger Details is Based on Contact no : " +contactNo);
			response.setData(option);
			return new ResponseEntity<ResponseStructure<Optional<Passenger>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data Available!!!!!!!!!! with contact  : " + contactNo);
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPagingAndSorting(int pageNo,int pageSize,String field){
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		Page<Passenger> getPassenger=passengerDao.getByPaginationAndSorting(pageNo, pageSize, field);
		if(!getPassenger.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger Details Based on Pagination and Sorting");
			response.setData(getPassenger);
			return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data Available!!!!!!!!!!" );
	}

}
