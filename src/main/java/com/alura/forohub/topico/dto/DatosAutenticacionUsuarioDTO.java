// DatosAutenticacionUsuarioDTO.java
package com.alura.forohub.topico.dto;

import jakarta.validation.constraints.NotBlank;

public record DatosAutenticacionUsuarioDTO(@NotBlank String correo, @NotBlank String contrasena) {}