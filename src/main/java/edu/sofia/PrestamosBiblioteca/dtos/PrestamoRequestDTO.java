package edu.sofia.PrestamosBiblioteca.dtos;

import java.time.LocalDate;

public record PrestamoRequestDTO(
    Long usuarioId,
    Long libroId,
    LocalDate fecha,
    Integer dias
) {

}
