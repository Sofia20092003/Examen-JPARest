package edu.sofia.PrestamosBiblioteca.dtos;

import java.time.LocalDate;

public record PrestamoResponseDTO(
    Long id,
    String nombreUsuario,
    String tituloLibro,
    LocalDate fecha,
    Integer dias
) {

}
