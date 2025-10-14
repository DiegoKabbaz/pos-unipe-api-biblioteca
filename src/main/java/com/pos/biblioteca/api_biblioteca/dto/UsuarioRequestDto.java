package com.pos.biblioteca.api_biblioteca.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequestDto {
    private String nome;
    private String email;
    private String cpf;
}