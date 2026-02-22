package com.example.demo.Service;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Repository.GuestRepository;
import com.example.demo.Entity.Guest;

@Service
public class GuestService {

    @Autowired
    private GuestRepository repository;

    public List<Guest> getAll() {
        return repository.findAll();
    }

    public Guest save(Guest guest) {
        return repository.save(guest);
    }

    public Guest getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}