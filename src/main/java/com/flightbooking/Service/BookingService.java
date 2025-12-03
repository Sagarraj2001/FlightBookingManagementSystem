package com.flightbooking.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.BookingDAO;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.*;
import com.flightbooking.Exception.*;
import com.flightbooking.Repository.*;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

	@Autowired
	private BookingDAO bookingDao;

	@Autowired
	private PaymentRepository paymentRepo;

	@Autowired
	private FlightRepository flightRepo;

	@Autowired
	private BookingRepository bookingRepo;

	@Transactional
	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		ResponseStructure<Booking> response = new ResponseStructure<>();

		if (booking.getFlight() == null || booking.getFlight().getId() == null) {
			throw new IdNotFoundException("Flight ID must be provided");
		}
		Flight flight = flightRepo.findById(booking.getFlight().getId()).orElseThrow(
				() -> new NoRecordFoundException("Flight with ID: " + booking.getFlight().getId() + " not found"));

		booking.setFlight(flight);
		
		
		if (booking.getPassengers() == null || booking.getPassengers().isEmpty()) {
			throw new MissingInformation("Passenger information must be provided");
		}
		booking.getPassengers().forEach(passenger -> passenger.setBooking(booking));
		int passengerCount = booking.getPassengers().size();
		int availableSeats = flight.getTotalSeats();
		if (passengerCount > availableSeats) {
			throw new MissingInformation("The number of passengers  " + passengerCount + " exceeding available seats : "
					+ availableSeats + " in flight: " + flight.getAirline());
		}
		Double flightPrice = flight.getPrice();
		if (flightPrice == null) {
			throw new MissingInformation("Flight price information is missing");
		}
		double totalAmount = flightPrice * passengerCount;
		flight.setTotalSeats(availableSeats - passengerCount);

		if (booking.getPayment() == null) {
			booking.setPayment(new Payment());
		}
		booking.getPayment().setAmount(totalAmount);
		Booking createdBooking = bookingDao.createBooking(booking);
		if (createdBooking != null && createdBooking.getId() != null) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("New Booking record created successfully");
			response.setData(createdBooking);
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			throw new RecordAlreadyExixtsException("Booking record could not be created");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> allBooking = bookingDao.getAllBookings();
		if (!allBooking.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking's Data are");
			response.setData(allBooking);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<Optional<Booking>>> getBookingById(Long id) {
		ResponseStructure<Optional<Booking>> response = new ResponseStructure<Optional<Booking>>();
		Optional<Booking> option = bookingDao.getBookingById(id);
		if (option.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking's Data are Based on Id : " + id);
			response.setData(option);
			return new ResponseEntity<ResponseStructure<Optional<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Long id) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> allBooking = bookingDao.getBookingByFlightId(id);
		if (!allBooking.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking's Data are Based on Flight's Id : " + id);
			response.setData(allBooking);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime bookingDate) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> allBooking = bookingDao.getBookingByDate(bookingDate);
		if (!allBooking.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking data are Based on Date : " + bookingDate);
			response.setData(allBooking);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(String status) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> allBooking = bookingDao.getBookingByStatus(status);
		if (!allBooking.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking data Based on Status : " + status);
			response.setData(allBooking);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengersByBookingId(Long id) {
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> allPassenger = bookingDao.getPassengersByBookingId(id);
		if (!allPassenger.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger Data based on Booking Id : " + id);
			response.setData(allPassenger);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Record Available");
	}

	public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsByBookingId(Long id) {
		ResponseStructure<Payment> response = new ResponseStructure<>();
		Payment payment = bookingDao.getPaymentDetailsByBookingId(id);
		if (payment != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment details fetched successfully Based on Booking Id : " + id);
			response.setData(payment);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No Payment Found for Booking ID: " + id);
	}

	public ResponseEntity<ResponseStructure<Booking>> deleteBooking(Long id) {
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		Optional<Booking> option = bookingDao.getBookingById(id);
		if (option.isPresent()) {
			bookingDao.deleteBooking(option.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Data Deleted SuccessFully ");
			response.setData(option.get());
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("id not found");
	}

	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Long id, String status) {
		ResponseStructure<Booking> response = new ResponseStructure<>();

		Optional<Booking> optional = bookingDao.getBookingById(id);
		if (optional.isPresent()) {
			Booking existingBooking = optional.get();
			existingBooking.setStatus(status);
			Booking updatedBooking = bookingDao.createBooking(existingBooking);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Status updated successfully");
			response.setData(updatedBooking);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("Booking not found with ID: " + id);
	}

	public ResponseEntity<ResponseStructure<Booking>> linkPaymentToBooking(Long bookingId, Long paymentId) {
		ResponseStructure<Booking> structure = new ResponseStructure<>();
		Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
		Payment payment = paymentRepo.findById(paymentId).orElseThrow(() -> new RuntimeException("Payment not found"));
		booking.setPayment(payment);
		Booking updated = bookingRepo.save(booking);
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Payment linked successfully");
		structure.setData(updated);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(int pageNo, int pageSize,
			String field) {
		ResponseStructure<Page<Booking>> response = new ResponseStructure<>();
		Page<Booking> booking = bookingDao.getBookingByPaginationAndSorting(pageNo, pageSize, field);
		if (!booking.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All Booking Details fetched successfully Based on Pagination and Sorting");
			response.setData(booking);
			return new ResponseEntity<ResponseStructure<Page<Booking>>>(response, HttpStatus.OK);
		}
		throw new NoRecordFoundException("No data available");
	}

}
