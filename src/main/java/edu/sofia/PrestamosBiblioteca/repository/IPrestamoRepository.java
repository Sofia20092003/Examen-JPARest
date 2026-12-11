package edu.sofia.PrestamosBiblioteca.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sofia.PrestamosBiblioteca.entities.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);
}
