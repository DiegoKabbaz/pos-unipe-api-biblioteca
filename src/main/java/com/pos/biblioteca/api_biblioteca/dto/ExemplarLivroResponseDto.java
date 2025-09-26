package com.pos.biblioteca.api_biblioteca.dto;

import com.pos.biblioteca.api_biblioteca.entity.enums.StatusConservacao;
import com.pos.biblioteca.api_biblioteca.entity.enums.StatusLivro;
import java.util.UUID;

public record ExemplarLivroResponseDto(
        UUID id,
        StatusLivro statusLivro,
        StatusConservacao statusConservacao
) {}
