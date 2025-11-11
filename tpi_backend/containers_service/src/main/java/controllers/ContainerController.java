package controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import models.Container;
import services.ContainerService;

@RestController
@RequestMapping("api/containers")
@RequiredArgsConstructor
public class ContainerController {
    private final ContainerService contenedorServicio;

    @GetMapping
    public List<Container> listar() {
        return contenedorServicio.obtenerTodos();
    }

    @PostMapping
    public Container crear(@RequestBody Container contenedor) {
        return contenedorServicio.crear(contenedor);
    }
}
