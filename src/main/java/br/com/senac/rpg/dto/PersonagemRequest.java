package br.com.senac.rpg.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PersonagemRequest(
        Integer status,
        @NotNull(message = "usuarioId é obrigatório") Integer usuarioId,
        @NotBlank(message = "nome é obrigatório") @Size(max = 255) String nome,
        @Size(max = 50) String classe,
        Integer nivel,
        Integer pontosVida,
        Integer pontosMana,
        Integer pontosSonho,
        Integer sanidade,
        String historia,
        @Size(max = 255) String imagem
) {}
