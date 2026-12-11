package edu.sofia.PrestamosBiblioteca.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;
import edu.sofia.PrestamosBiblioteca.entities.Prestamo;
import edu.sofia.PrestamosBiblioteca.repository.IPrestamoRepository;

@Service
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired
    private IPrestamoRepository prestamosRepo;

    @Override
    @Transactional
    public List<PrestamoResponseDTO> listarPrestamos() {

        List<Prestamo> p = prestamosRepo.findAll();

        List<PrestamoResponseDTO> pDTO = new ArrayList<>();

        for (Prestamo prestamo : p) {
            pDTO.add(new PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(), prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias()));
        }
        
        return pDTO;
        
    }

}
