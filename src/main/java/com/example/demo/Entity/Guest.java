package com.example.demo.Entity;

import jakarta.persistence.*;


import java.time.LocalDateTime;
@Entity
@Table(name = "guests")
@Data
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;
    private String lastName;
    private String middleName;
    private String email;
    private String phoneNumber;
    private String cpNumber;
    private String address;
    private String idType;

    private Boolean isDeleted = false;
}