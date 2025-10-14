package com.pos.biblioteca.api_biblioteca.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class UsuarioResponseDto {
    private UUID id;
    private String nome;
    private String email;
    private String cpf;
}