package br.com.senac.rpg.dto;

public record RegraResponse(
        Integer id,
        Integer status,
        String titulo,
        String descricao,
        String categoria
) {}
