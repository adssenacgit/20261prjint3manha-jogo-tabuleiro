package br.com.senac.rpg.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HabilidadeRequest(
        Integer status,
        @NotNull(message = "personagemId é obrigatório") Integer personagemId,
        @NotBlank(message = "nome é obrigatório") @Size(max = 255) String nome,
        @Size(max = 50) String tipo,
        @Size(max = 255) String imagem,
        String descricao
) {}
