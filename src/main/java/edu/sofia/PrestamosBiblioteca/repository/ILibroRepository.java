package edu.sofia.PrestamosBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sofia.PrestamosBiblioteca.entities.Libro;

public interface ILibroRepository extends JpaRepository<Libro, Long>{

}
