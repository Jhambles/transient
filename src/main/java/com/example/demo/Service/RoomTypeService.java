package com.example.demo.Service;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Repository.RoomTypeRepository;
import com.example.demo.Entity.RoomType;

@Service
public class RoomTypeService {

    @Autowired
    private RoomTypeRepository repository;

    public List<RoomType> getAll() {
        return repository.findAll();
    }

    public RoomType save(RoomType roomType) {
        return repository.save(roomType);
    }

    public RoomType getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}