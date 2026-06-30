package br.com.senac.rpg.dto;

public record AmeacaResponse(
        Integer id,
        Integer status,
        String nome,
        String tipo,
        Integer nivel,
        Integer vida,
        String descricao,
        String imagem
) {}
