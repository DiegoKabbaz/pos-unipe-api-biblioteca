package com.pos.biblioteca.api_biblioteca.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
public class LivroRequestDto {
    private String titulo;
    private String descricao;
    private Integer qtdePaginas;
    private Set<UUID> autoresIds;
}