package com.tuorg.carroapi.repository;

import com.tuorg.carroapi.model.Carro;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface CarroRepository extends ReactiveCrudRepository<Carro, Long> {
    Flux<Carro> findByDisponibleTrue();
}