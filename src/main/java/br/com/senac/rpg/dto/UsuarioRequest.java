package br.com.senac.rpg.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
        Integer status,
        @NotBlank(message = "nome é obrigatório") @Size(max = 255) String nome,
        @NotBlank(message = "email é obrigatório") @Email(message = "email inválido") @Size(max = 255) String email,
        @NotBlank(message = "senha é obrigatória") @Size(max = 255) String senha,
        @Size(max = 255) String imagem
) {}
