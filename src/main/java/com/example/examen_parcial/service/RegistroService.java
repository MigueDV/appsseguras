package com.example.examen_parcial.service;


import org.springframework.stereotype.Service;

import com.example.examen_parcial.dto.RegistroRequest;
import com.example.examen_parcial.model.Trabajador;
import com.example.examen_parcial.repository.TrabajadorRepository;

@Service
public class RegistroService {

    private final TrabajadorRepository trabajadorRepository;

    public RegistroService(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    public String registrarTrabajador(RegistroRequest request) {

        // Verificar DNI duplicado
        if(trabajadorRepository.findByDni(request.getDni()).isPresent()){
            return "El DNI ya se encuentra registrado";
        }

        // Verificar límite de registros
        long total = trabajadorRepository.count();

        if(total >= 500){
            return "El evento ya alcanzó su capacidad máxima";
        }

        Trabajador trabajador = new Trabajador();

        trabajador.setNombreCompleto(request.getNombreCompleto());
        trabajador.setDni(request.getDni());
        trabajador.setArea(request.getArea());
        trabajador.setEmail(request.getEmail());

        trabajadorRepository.save(trabajador);

        return "Registro exitoso";
    }

}
