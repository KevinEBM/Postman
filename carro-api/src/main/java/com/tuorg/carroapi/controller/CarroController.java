package com.tuorg.carroapi.controller;

import com.tuorg.carroapi.model.Carro;
import com.tuorg.carroapi.service.CarroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/carros")
public class CarroController {
    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Carro> listar() {
        return service.listar();
    }

    @GetMapping("/disponibles")
    public Flux<Carro> listarDisponibles() {
        return service.listarDisponibles();
    }

    @GetMapping("/{id}")
    public Mono<Carro> obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Carro> crear(@RequestBody @Valid Carro car) {
        return service.crear(car);
    }

    @PutMapping("/{id}")
    public Mono<Carro> actualizar(@PathVariable Long id, @RequestBody Carro car) {
        return service.actualizar(id, car);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}
