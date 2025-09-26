package com.pos.biblioteca.api_biblioteca.dto;


import java.util.Set;
import java.util.UUID;

public record LivroResponseDto(UUID id, String titulo, String descricao, Integer qtdePaginas, Set<AutorDto> autores) {
}