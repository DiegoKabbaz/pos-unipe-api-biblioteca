package com.pos.biblioteca.api_biblioteca.service;

import com.pos.biblioteca.api_biblioteca.dto.ContagemExemplaresDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroResponseDto;

import java.util.List;
import java.util.UUID;

public interface LivroService {

    LivroResponseDto criarLivro(LivroRequestDto livroDto);

    List<LivroResponseDto> getTodosOsLivros();

    LivroResponseDto getLivroPorId(UUID id);

    LivroResponseDto atualizarLivro(UUID id, LivroRequestDto livroDto);

    void removerLivro(UUID id);

    ContagemExemplaresDto contarExemplaresPorLivro(UUID livroId);
}