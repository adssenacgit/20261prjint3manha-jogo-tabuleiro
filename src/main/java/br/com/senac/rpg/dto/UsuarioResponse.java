package br.com.senac.rpg.dto;

import java.time.LocalDateTime;

public record UsuarioResponse(
        Integer id,
        Integer status,
        String nome,
        String email,
        LocalDateTime dataCadastro,
        String imagem
) {}
