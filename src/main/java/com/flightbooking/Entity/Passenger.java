package com.flightbooking.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer age;
    private String gender;
    @Column(unique = true ,nullable = true)
    private String seatNumber;
    @Column(unique = true ,nullable = true)
    private Long contactNo;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn
    private Booking booking;
}

