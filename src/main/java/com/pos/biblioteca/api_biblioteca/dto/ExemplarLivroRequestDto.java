package com.pos.biblioteca.api_biblioteca.dto;

import com.pos.biblioteca.api_biblioteca.entity.enums.StatusConservacao;
import java.util.UUID;


public record ExemplarLivroRequestDto(
        UUID livroId,
        StatusConservacao statusConservacao
) {}
