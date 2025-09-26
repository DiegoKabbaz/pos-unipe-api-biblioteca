package com.pos.biblioteca.api_biblioteca.service;

import java.util.List;
import java.util.UUID;

import com.pos.biblioteca.api_biblioteca.dto.ContagemExemplaresDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroResponseDto;


public interface LivroService {
    LivroResponseDto criarLivro(LivroRequestDto livroDto);
    List<LivroResponseDto> listarLivros(String titulo);
    LivroResponseDto obterLivroPorId(UUID id);
    LivroResponseDto alterarLivro(UUID id, LivroRequestDto livroDto);
    void removerLivro(UUID id);
    ContagemExemplaresDto contarExemplaresPorLivro(UUID livroId);
}