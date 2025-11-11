package services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import models.Container;
import models.EstadoContenedor;
import repositories.ContainerRepository;

@Service
@RequiredArgsConstructor
public class ContainerService {
    private final ContainerRepository contenedorRepositorio;

    public List<Container> obtenerTodos() {
        return contenedorRepositorio.findAll();
    }

    public Container crear(Container contenedor) {
        if (contenedor.getEstado() == null) {
            contenedor.setEstado(EstadoContenedor.DISPONIBLE);
        }

        Optional<Container> existente = contenedorRepositorio.findAll().stream()
                .filter(c -> c.getIdentificacionUnica().equalsIgnoreCase(contenedor.getIdentificacionUnica()))
                .findFirst();

        if (existente.isPresent()) {
            throw new IllegalArgumentException("Ya existe un contenedor con esa identificación");
        }

        return contenedorRepositorio.save(contenedor);
    }

     public Container obtenerPorId(Long id) {
        return contenedorRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Contenedor no encontrado con ID: " + id));
    }

    public Container cambiarEstado(Long id, EstadoContenedor nuevoEstado) {
        Container contenedor = obtenerPorId(id);
        contenedor.setEstado(nuevoEstado);
        return contenedorRepositorio.save(contenedor);
    }

    public List<Container> obtenerDisponibles() {
        return contenedorRepositorio.findByEstado(EstadoContenedor.DISPONIBLE);
    }

    public void eliminar(Long id) {
        if (!contenedorRepositorio.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: contenedor no encontrado");
        }
        contenedorRepositorio.deleteById(id);
    }
}
