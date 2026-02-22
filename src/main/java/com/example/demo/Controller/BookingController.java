package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Service.BookingService;
import com.example.demo.Entity.Booking;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "bookings";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "booking-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Booking booking) {
        service.save(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/bookings";
    }
}