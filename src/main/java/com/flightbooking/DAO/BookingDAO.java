package com.flightbooking.DAO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.Booking;
import com.flightbooking.Entity.Passenger;
import com.flightbooking.Entity.Payment;
import com.flightbooking.Repository.BookingRepository;

@Repository
public class BookingDAO {

	@Autowired
	private BookingRepository bookingRepo;
	
	public Booking createBooking(Booking booking) {
		return bookingRepo.save(booking);
	}
	
	public List<Booking> getAllBookings(){
		return bookingRepo.findAll();
	}
	
	public Optional<Booking> getBookingById(Long id){
		return bookingRepo.findById(id);
	}
	
	public List<Booking> getBookingByFlightId(Long id){
		return bookingRepo.findByFlightId(id);
	}
	
	public List<Booking> getBookingByDate(LocalDateTime bookingDate){
		return bookingRepo.findByBookingDate(bookingDate);
	}
	
	public List<Booking> getBookingByStatus(String status){
		return bookingRepo.findByStatus(status);
	}
	
	public List<Passenger> getPassengersByBookingId(Long id){
		return bookingRepo.findPassengersByBookingId(id);
	}
	
	public Payment getPaymentDetailsByBookingId(Long id){
		return bookingRepo.findPaymentByBookingId(id);
	}
	
	public void deleteBooking(Booking booking) {
		bookingRepo.delete(booking);
	}
	
	public Page<Booking> getBookingByPaginationAndSorting(int pageNo,int pageSize,String field){
		return bookingRepo.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
	
	
	
	
 }
