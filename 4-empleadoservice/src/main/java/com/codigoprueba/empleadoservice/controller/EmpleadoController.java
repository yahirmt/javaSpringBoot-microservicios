package com.codigoprueba.empleadoservice.controller;

import com.codigoprueba.empleadoservice.entity.Empleado;
import com.codigoprueba.empleadoservice.repository.EmpleadoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmpleadoController {
    private EmpleadoRepository empleadoRepository;

    public EmpleadoController(EmpleadoRepository repository) {
        this.empleadoRepository = repository;
    }

    @GetMapping("/holamundo")
    public ResponseEntity<String> holamundo() {
        return ResponseEntity.ok("Holamundo");
    }

    @GetMapping("/empleados")
    public ResponseEntity<List<Empleado>> findAll() {
        return ResponseEntity.ok(empleadoRepository.findAll());
    }

}
