package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.RoomType;

public interface RoomTypeRepository extends JpaRepository<RoomType, Integer> {
}