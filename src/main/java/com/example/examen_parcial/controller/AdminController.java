package com.example.examen_parcial.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.examen_parcial.repository.TrabajadorRepository;

@Controller
public class AdminController {

    private final TrabajadorRepository trabajadorRepository;

    public AdminController(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    @GetMapping("/admin")
    public String panelAdmin(Model model){

        model.addAttribute("trabajadores", trabajadorRepository.findAll());

        return "admin";
    }

}