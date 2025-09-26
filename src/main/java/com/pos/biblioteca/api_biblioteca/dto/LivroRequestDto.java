package com.pos.biblioteca.api_biblioteca.dto;


import java.util.Set;
import java.util.UUID;

public record LivroRequestDto(String titulo, String descricao, Integer qtdePaginas, Set<UUID> autoresIds) {
}