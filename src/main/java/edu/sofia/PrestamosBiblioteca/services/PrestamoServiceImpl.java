package edu.sofia.PrestamosBiblioteca.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.sofia.PrestamosBiblioteca.dtos.PrestamoRequestDTO;
import edu.sofia.PrestamosBiblioteca.dtos.PrestamoResponseDTO;
import edu.sofia.PrestamosBiblioteca.entities.Libro;
import edu.sofia.PrestamosBiblioteca.entities.Prestamo;
import edu.sofia.PrestamosBiblioteca.entities.Usuario;
import edu.sofia.PrestamosBiblioteca.repository.ILibroRepository;
import edu.sofia.PrestamosBiblioteca.repository.IPrestamoRepository;
import edu.sofia.PrestamosBiblioteca.repository.IUsuarioRepository;

@Service
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired
    private IPrestamoRepository prestamosRepo;

    @Autowired
    private ILibroRepository libroRepo;

    @Autowired
    private IUsuarioRepository usuarioRepo;

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarPrestamos() {

        List<Prestamo> p = prestamosRepo.findAll();

        List<PrestamoResponseDTO> pDTO = new ArrayList<>();

        for (Prestamo prestamo : p) {
            pDTO.add(new PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(), prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias()));
        }
        
        return pDTO;
        
    }

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponseDTO buscarPorId(Long id) {
        Optional<Prestamo> opt = prestamosRepo.findById(id);

        if (!opt.isPresent()) {
            throw new IllegalArgumentException("No existe ese id");
        }

        Prestamo p = opt.get();

        return new PrestamoResponseDTO(p.getId(), p.getUsuario().getNombre(), p.getLibro().getTitulo(), p.getFecha(), p.getDias());
    }

    @Override
    @Transactional
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO dto) {

        Optional<Libro> optLibro = libroRepo.findById(dto.libroId());
        if (!optLibro.isPresent()) {
            throw new IllegalArgumentException("No existe ese id de ese libro");
        }

        Libro l = optLibro.get();

        Optional<Usuario>  optUsuario = usuarioRepo.findById(dto.usuarioId());
        if (!optUsuario.isPresent()) {
            throw new IllegalArgumentException("No existe ese id de ese usuario");
        }
        
        Usuario u = optUsuario.get();
        Prestamo p = new Prestamo(u, l, dto.fecha(), dto.dias());

        return new PrestamoResponseDTO(p.getId(),p.getUsuario().getNombre(),p.getLibro().getTitulo(), p.getFecha(), p.getDias());
    }

    @Override
    @Transactional
    public PrestamoResponseDTO actualizarPrestamo(Long id, PrestamoRequestDTO dto) {
        Optional<Libro> optLibro = libroRepo.findById(dto.libroId());
        if (!optLibro.isPresent()) {
            throw new IllegalArgumentException("No existe ese id de ese libro");
        }

        Libro l = optLibro.get();

        Optional<Usuario>  optUsuario = usuarioRepo.findById(dto.usuarioId());
        if (!optUsuario.isPresent()) {
            throw new IllegalArgumentException("No existe ese id de ese usuario");
        }
        
        Usuario u = optUsuario.get();

        Optional<Prestamo> optPrestamo = prestamosRepo.findById(id);
        if (!optPrestamo.isPresent()) {
            throw new IllegalArgumentException("No existe ese id");
        }

        Prestamo p = optPrestamo.get();

        p.setLibro(l);
        p.setUsuario(u);
        p.setFecha(dto.fecha());
        p.setDias(dto.dias());

        prestamosRepo.save(p);

        return new PrestamoResponseDTO(p.getId(),p.getUsuario().getNombre(),p.getLibro().getTitulo(), p.getFecha(), p.getDias());

    }

    @Override
    @Transactional(readOnly = true)
    public void borrarPrestamo(Long id) {
      prestamosRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> buscarPorUsuario(Long id) {
      List<Prestamo> pList = prestamosRepo.findByUsuarioId(id);

      List<PrestamoResponseDTO> pDto = new ArrayList<>();

      for (Prestamo p : pList) {
        pDto.add(new PrestamoResponseDTO(p.getId(), p.getUsuario().getNombre(), p.getLibro().getTitulo(), p.getFecha(), p.getDias()));
      }

      return pDto;
    }

}
