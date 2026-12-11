package edu.sofia.PrestamosBiblioteca.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoRequestDTO;
import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;
import edu.sofia.PrestamosBiblioteca.services.IPrestamoService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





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

    @PostMapping
    public ResponseEntity<PrestamoResponseDTO> crearPrestamo(@RequestBody PrestamoRequestDTO dto) {
        try {
            return ResponseEntity.ok(prestamoService.crearPrestamo(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> actualizarPrestamo(@PathVariable Long id, @RequestBody PrestamoRequestDTO dto) {
       
        try {
            return ResponseEntity.ok(prestamoService.actualizarPrestamo(id, dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
        
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPrestamo(@PathVariable Long id){
        prestamoService.borrarPrestamo(id);
        return ResponseEntity.noContent().build();
    }
    
   @GetMapping("/usuario/{id}")
   public ResponseEntity<List<PrestamoResponseDTO>> buscarPorUsuario(@PathVariable("id") Long id) {
       return ResponseEntity.ok(prestamoService.buscarPorUsuario(id));
   }
   
    

}
