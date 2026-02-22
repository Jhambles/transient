package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Service.RoomService;
import com.example.demo.Entity.Room;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "rooms";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("room", new Room());
        return "room-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Room room) {
        service.save(room);
        return "redirect:/rooms";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/rooms";
    }
}