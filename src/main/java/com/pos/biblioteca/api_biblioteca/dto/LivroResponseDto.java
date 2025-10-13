package com.pos.biblioteca.api_biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LivroResponseDto {
    private UUID id;
    private String titulo;
    private String descricao;
    private Integer qtdePaginas;
    private Set<AutorDto> autores;
}