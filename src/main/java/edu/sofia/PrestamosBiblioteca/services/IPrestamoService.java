package edu.sofia.PrestamosBiblioteca.services;

import java.util.List;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoRequestDTO;
import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;

public interface IPrestamoService {

    public List<PrestamoResponseDTO> listarPrestamos();
    public PrestamoResponseDTO buscarPorId(Long id);
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO dto);
    public PrestamoResponseDTO actualizarPrestamo(Long id, PrestamoRequestDTO dto);
    public void borrarPrestamo(Long id);
    public List<PrestamoResponseDTO> buscarPorUsuario(Long id);
}
