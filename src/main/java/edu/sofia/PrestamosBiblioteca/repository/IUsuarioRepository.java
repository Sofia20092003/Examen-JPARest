package edu.sofia.PrestamosBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sofia.PrestamosBiblioteca.entities.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Long>{

}
