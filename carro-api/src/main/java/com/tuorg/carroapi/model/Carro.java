package com.tuorg.carroapi.model;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("carros")
public record Carro(
        @Id Long id,
        @NotBlank(message = "marca es obligatoria") String marca,
        @NotBlank(message = "modelo es obligatorio") String modelo,
        @Min(value = 1886, message = "año inválido") Integer anio,
        @DecimalMin(value = "0.0", inclusive = true, message = "precio inválido") BigDecimal precio,
        @NotNull Boolean disponible,
        @Column("creado_en") LocalDateTime creadoEn
) {}
