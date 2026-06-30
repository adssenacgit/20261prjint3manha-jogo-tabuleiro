package br.com.senac.rpg.dto;

public record HabilidadeResponse(
        Integer id,
        Integer status,
        Integer personagemId,
        String personagemNome,
        String nome,
        String tipo,
        String descricao,
        String imagem
) {}
