package edu.sofia.PrestamosBiblioteca.services;

import java.util.List;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;

public interface IPrestamoService {

    public List<PrestamoResponseDTO> listarPrestamos();
}
