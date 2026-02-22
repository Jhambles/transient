package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Service.PaymentService;
import com.example.demo.Entity.Payment;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "payments";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("payment", new Payment());
        return "payment-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Payment payment) {
        service.save(payment);
        return "redirect:/payments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/payments";
    }
}