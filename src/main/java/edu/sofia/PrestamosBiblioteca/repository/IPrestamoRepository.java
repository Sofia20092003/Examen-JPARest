package edu.sofia.PrestamosBiblioteca.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sofia.PrestamosBiblioteca.entities.Prestamo;

public interface IPrestamoRepository extends JpaRepository <Long, Prestamo>{

    
}
