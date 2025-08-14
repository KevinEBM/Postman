package com.tuorg.carroapi.service;

import com.tuorg.carroapi.model.Carro;
import com.tuorg.carroapi.repository.CarroRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CarroService {
    private final CarroRepository repo;

    public CarroService(CarroRepository repo) {
        this.repo = repo;
    }

    public Flux<Carro> listar() {
        return repo.findAll();
    }

    public Flux<Carro> listarDisponibles() {
        return repo.findByDisponibleTrue();
    }

    public Mono<Carro> obtener(Long id) {
        return repo.findById(id);
    }

    public Mono<Carro> crear(Carro car) {
        // id y creadoEn lo maneja MySQL (auto_increment y default CURRENT_TIMESTAMP)
        return repo.save(new Carro(null, car.marca(), car.modelo(), car.anio(), car.precio(),
                car.disponible() != null ? car.disponible() : Boolean.TRUE, null));
    }

    public Mono<Carro> actualizar(Long id, Carro car) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Carro no encontrado")))
                .flatMap(ex -> repo.save(new Carro(
                        ex.id(),
                        car.marca() != null ? car.marca() : ex.marca(),
                        car.modelo() != null ? car.modelo() : ex.modelo(),
                        car.anio() != null ? car.anio() : ex.anio(),
                        car.precio() != null ? car.precio() : ex.precio(),
                        car.disponible() != null ? car.disponible() : ex.disponible(),
                        ex.creadoEn()
                )));
    }

    public Mono<Void> eliminar(Long id) {
        return repo.deleteById(id);
    }
}
