package com.flightbooking.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.flightbooking.Entity.Booking;
import com.flightbooking.Entity.Passenger;
import com.flightbooking.Entity.Payment;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStatus(String status);
    List<Booking> findByBookingDate(LocalDateTime bookingDate);
    List<Booking> findByFlightId(Long flightId);

    @Query("SELECT b.passengers FROM Booking b WHERE b.id = ?1")
    public List<Passenger> findPassengersByBookingId(Long bookingId);

    @Query("SELECT b.payment FROM Booking b WHERE b.id = ?1")
    public Payment findPaymentByBookingId(Long bookingId);
}

