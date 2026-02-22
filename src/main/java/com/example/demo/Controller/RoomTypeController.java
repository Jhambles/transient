package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Service.RoomTypeService;
import com.example.demo.Entity.RoomType;

@Controller
@RequestMapping("/room-types")
public class RoomTypeController {

    @Autowired
    private RoomTypeService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "room-types";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("roomType", new RoomType());
        return "room-type-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute RoomType roomType) {
        service.save(roomType);
        return "redirect:/room-types";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/room-types";
    }
}