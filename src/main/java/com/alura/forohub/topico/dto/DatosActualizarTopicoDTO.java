package com.alura.forohub.topico.dto;

import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopicoDTO(
        @NotNull Long id,
        String titulo,
        String mensaje,
        Long autorId,
        Long cursoId,
        String status
) {}