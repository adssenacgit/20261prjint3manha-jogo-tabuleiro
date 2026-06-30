package br.com.senac.rpg.dto;

public record PersonagemResponse(
        Integer id,
        Integer status,
        Integer usuarioId,
        String usuarioNome,
        String nome,
        String classe,
        Integer nivel,
        Integer pontosVida,
        Integer pontosMana,
        Integer pontosSonho,
        Integer sanidade,
        String historia,
        String imagem
) {}
