package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    private String paymentType;
    private Double amount;

    private LocalDateTime paymentDate;

    private Boolean isDeleted = false;
}