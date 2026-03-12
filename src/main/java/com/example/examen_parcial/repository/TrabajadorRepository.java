package com.example.examen_parcial.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.examen_parcial.model.Trabajador;
import java.util.Optional;

public interface TrabajadorRepository extends JpaRepository<Trabajador, Long> {

    Optional<Trabajador> findByDni(String dni);

}