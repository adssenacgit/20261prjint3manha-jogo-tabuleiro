package br.com.senac.rpg.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AmeacaRequest(
        Integer status,
        @NotBlank(message = "nome é obrigatório") @Size(max = 50) String nome,
        @Size(max = 50) String tipo,
        Integer nivel,
        Integer vida,
        String descricao,
        String imagem
) {}
