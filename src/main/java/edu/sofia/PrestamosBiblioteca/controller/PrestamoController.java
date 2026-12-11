package edu.sofia.PrestamosBiblioteca.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;
import edu.sofia.PrestamosBiblioteca.services.IPrestamoService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    private IPrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<List<PrestamoResponseDTO>> listarPrestamos() {
        return ResponseEntity.ok(prestamoService.listarPrestamos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(prestamoService.buscarPorId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    

}
