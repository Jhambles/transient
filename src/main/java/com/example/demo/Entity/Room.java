package com.example.demo.Entity;
import lombok.Data;
import jakarta.persistence.*;


@Entity
@Table(name = "rooms")
@Data
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "room_number")
    private String roomNumber;

    @Column(name = "room_rate")
    private Double roomRate;

}