package br.com.senac.rpg.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegraRequest(
        Integer status,
        @NotBlank(message = "titulo é obrigatório") @Size(max = 255) String titulo,
        String descricao,
        @Size(max = 50) String categoria
) {}
