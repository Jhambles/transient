package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Service.GuestService;
import com.example.demo.Entity.Guest;

@Controller
@RequestMapping("/guests")
public class GuestController {

    @Autowired
    private GuestService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "guests";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("guest", new Guest());
        return "guest-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Guest guest) {
        service.save(guest);
        return "redirect:/guests";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/guests";
    }
}