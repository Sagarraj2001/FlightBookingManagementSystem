package com.flightbooking.Controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Entity.Booking;
import com.flightbooking.Entity.Passenger;
import com.flightbooking.Entity.Payment;
import com.flightbooking.Service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

	@Autowired
	private BookingService bookingService;

	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> saveBooking(@RequestBody Booking booking) {
		return bookingService.createBooking(booking);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
		return bookingService.getAllBookings();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Booking>>> getBookingById(@PathVariable Long id) {
		return bookingService.getBookingById(id);
	}

	@GetMapping("/flight/{id}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Long id) {
		return bookingService.getBookingByFlightId(id);
	}

	@GetMapping("/bookingDate/{bookingDate}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDateTime bookingDate) {
		return bookingService.getBookingByDate(bookingDate);
	}

	@GetMapping("/bookingStatus/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable String status) {
		return bookingService.getBookingByStatus(status);
	}

	@GetMapping("/passenger/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengersByBookingId(@PathVariable Long id) {
		return bookingService.getPassengersByBookingId(id);
	}

	@GetMapping("/payment/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsByBookingId(@PathVariable Long id) {
		return bookingService.getPaymentDetailsByBookingId(id);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> deleteBooking(@PathVariable Long id) {
		return bookingService.deleteBooking(id);
	}

	@PutMapping("/updateStatus/{id}")
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Long id,
			@RequestBody Booking booking) {
		return bookingService.updateBookingStatus(id, booking.getStatus());
	}

	@PutMapping("/{bookingId}/payment/{paymentId}")
	public ResponseEntity<ResponseStructure<Booking>> addPaymentToBooking(
	        @PathVariable Long bookingId,
	        @PathVariable Long paymentId) {
	    return bookingService.linkPaymentToBooking(bookingId, paymentId);
	}
	
	@GetMapping("/paging/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPagingAndSorting(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field){
		return bookingService.getBookingByPaginationAndSorting(pageNo, pageSize, field);
	}

}
