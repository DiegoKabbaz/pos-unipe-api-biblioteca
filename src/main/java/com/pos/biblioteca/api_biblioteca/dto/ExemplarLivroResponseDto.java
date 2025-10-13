package com.pos.biblioteca.api_biblioteca.dto;

import com.pos.biblioteca.api_biblioteca.enums.StatusConservacao;
import com.pos.biblioteca.api_biblioteca.enums.StatusLivro;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class ExemplarLivroResponseDto {
    private UUID id;
    private UUID livroId;
    private StatusLivro statusLivro;
    private StatusConservacao statusConservacao;
}