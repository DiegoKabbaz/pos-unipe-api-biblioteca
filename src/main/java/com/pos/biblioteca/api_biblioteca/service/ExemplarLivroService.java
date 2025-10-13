package com.pos.biblioteca.api_biblioteca.service;

import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroResponseDto;

import java.util.List;
import java.util.UUID;

public interface ExemplarLivroService {
    ExemplarLivroResponseDto criarExemplar(ExemplarLivroRequestDto requestDto);
    List<ExemplarLivroResponseDto> listarTodos();
    ExemplarLivroResponseDto buscarPorId(UUID id);
    void deletar(UUID id);
}