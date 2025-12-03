package com.flightbooking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.FlightDAO;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Flight;
import com.flightbooking.Exception.IdNotFoundException;
import com.flightbooking.Exception.NoRecordFoundException;

@Service
public class FlightService {

	@Autowired
	private FlightDAO flightDao;

	public ResponseEntity<ResponseStructure<Flight>> saveFlight(Flight flight) {
		ResponseStructure<Flight> response = new ResponseStructure<>();
		Flight saveFlight = flightDao.saveFlight(flight);
		if (saveFlight != null) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Flight's Data is saved");
			response.setData(saveFlight);
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<ResponseStructure<Flight>>(HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights() {
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		List<Flight> flights = flightDao.getAllFlights();
		if (!flights.isEmpty()) {
		    response.setStatusCode(HttpStatus.OK.value());
		    response.setMessage("Flights Data are fetched successfully");
		    response.setData(flights);
		    return new ResponseEntity<>(response, HttpStatus.OK);
		}

		throw new NoRecordFoundException("No data avaialable !!!!");
	}

	public ResponseEntity<ResponseStructure<Optional<Flight>>> getFlightById(Long id) {
		ResponseStructure<Optional<Flight>> response = new ResponseStructure<>();
		Optional<Flight> flight = flightDao.getFlightId(id);
		if (flight.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting Flight't Data on given Id :  "+id);
			response.setData(flight);
			return new ResponseEntity<ResponseStructure<Optional<Flight>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable !!!!");
	}

	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(String source,
			String destination) {
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		List<Flight> flights = flightDao.getFlightBySourceAndDestination(source, destination);
		if (!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flights Data are available from: " + source + " to " + destination);
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable !!!!");
	}

	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirlines(String airline) {
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		List<Flight> flights = flightDao.getByAirlines(airline);
		if (!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flighs are Based on the given Airlines " + airline);
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data avaialable !!!!");
	}

	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight) {
		ResponseStructure<Flight> response = new ResponseStructure<>();
		Optional<Flight> option = flightDao.getFlightId(flight.getId());
		if (option.isPresent()) {
			Flight existingFlight = option.get();
			existingFlight.setAirline(flight.getAirline());
			existingFlight.setSource(flight.getSource());
			existingFlight.setDestination(flight.getDestination());
			existingFlight.setDepartureTime(flight.getDepartureTime());
			existingFlight.setArrivalTime(flight.getArrivalTime());
			existingFlight.setTotalSeats(flight.getTotalSeats());
			existingFlight.setPrice(flight.getPrice());
			Flight updatedFlight = flightDao.saveFlight(existingFlight);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight updated successfully");
			response.setData(updatedFlight);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}

		throw new IdNotFoundException("Id doesn't match");
	}

	public ResponseEntity<ResponseStructure<Flight>> deleteFlightById(Long id) {
		ResponseStructure<Flight> response = new ResponseStructure<>();
		Optional<Flight> option = flightDao.getFlightId(id);
		if (option.isPresent()) {
			flightDao.deleteFlight(option.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flighs are Deleted");
			response.setData(option.get());
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("Id doesn't match");
	}

	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightByPaginationAndSorting(int pageNo, int pageSize,
			String field) {
		ResponseStructure<Page<Flight>> response = new ResponseStructure<>();
		Page<Flight> flights = flightDao.getFlightByPaginationAndSorting(pageNo, pageSize, field);
		if (!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All Flights Data fetched successfully Based on Pagination and Sorting");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<Page<Flight>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data available");
	}
}
